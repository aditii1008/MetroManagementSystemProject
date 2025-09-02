package com.metro.service;

import com.metro.model.User;
import com.metro.model.Transaction;
import com.metro.persistence.MetroDao;
import com.metro.persistence.MetroDaoImpl;

import java.time.LocalDateTime;
import java.util.List;

public class MetroServiceImpl implements MetroService {

    private final MetroDao metroDao = new MetroDaoImpl();

    private static final double MIN_BALANCE = 20.0;      // Minimum balance required to swipe in
    private static final double PENALTY_FARE = 30.0;     // Penalty if swipe in and out at same station
    private static final double PER_STATION_FARE = 10.0; // Fare per station traveled

    @Override
    public boolean signup(String userId, String name, String password, double initialBalance) throws Exception {
        User user = new User(userId, name, password, initialBalance);
        return metroDao.signup(user);
    }

    @Override
    public User login(String userId, String password) throws Exception {
        return metroDao.login(userId, password);
    }

    @Override
    public boolean swipeIn(User user, String stationName) throws Exception {
        if (user.getBalance() < MIN_BALANCE) {
            throw new Exception("Insufficient balance! Please recharge at least ₹" + MIN_BALANCE);
        }

        if (user.getSwipeInStation() != null) {
            throw new Exception("User already swiped in at: " + user.getSwipeInStation());
        }

        user.setSwipeInStation(stationName);
        metroDao.updateUser(user);

        Transaction txn = new Transaction(user.getUserId(), "SWIPE_IN", 0.0, stationName, LocalDateTime.now());
        return metroDao.addTransaction(txn);
    }

    @Override
    public boolean swipeOut(User user, String stationName) throws Exception {
        String startStation = user.getSwipeInStation();
        if (startStation == null) {
            throw new Exception("User has not swiped in yet!");
        }

        double fare;
        if (startStation.equals(stationName)) {
            fare = PENALTY_FARE; // Same station penalty
        } else {
            int startPos = metroDao.getStationPosition(startStation);
            int endPos = metroDao.getStationPosition(stationName);
            int distance = Math.abs(endPos - startPos);
            fare = distance * PER_STATION_FARE;
        }

        if (user.getBalance() < fare) {
            throw new Exception("Insufficient balance for fare ₹" + fare + ". Please recharge!");
        }

        user.setBalance(user.getBalance() - fare);
        user.setSwipeInStation(null); // reset swipe
        metroDao.updateUser(user);

        Transaction txn = new Transaction(user.getUserId(), "SWIPE_OUT", fare, stationName, LocalDateTime.now());
        return metroDao.addTransaction(txn);
    }

    @Override
    public boolean recharge(User user, double amount, LocalDateTime timestamp) throws Exception {
        if (amount <= 0) throw new Exception("Recharge amount must be positive!");

        user.setBalance(user.getBalance() + amount);
        metroDao.updateUser(user);

        Transaction txn = new Transaction(user.getUserId(), "RECHARGE", amount, null, timestamp);
        return metroDao.addTransaction(txn);
    }

    @Override
    public List<Transaction> getTransactionHistory(String userId) throws Exception {
        return metroDao.getTransactionsByUser(userId);
    }

    // ✅ Added missing method
    @Override
    public List<String> getAllStations() {
        return metroDao.getAllStations();
    }
}
