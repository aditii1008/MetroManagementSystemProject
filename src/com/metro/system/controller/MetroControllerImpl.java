package com.metro.system.controller;

import com.metro.model.User;
import com.metro.model.Transaction;
import com.metro.service.MetroService;
import com.metro.service.MetroServiceImpl;

import java.time.LocalDateTime;
import java.util.List;

public class MetroControllerImpl implements MetroController {

    private final MetroService metroService = new MetroServiceImpl();

    @Override
    public boolean signup(String userId, String name, String password, double initialBalance) {
        try {
            return metroService.signup(userId, name, password, initialBalance);
        } catch (Exception e) {
            System.out.println("❌ Signup failed: " + e.getMessage());
            return false;
        }
    }

    @Override
    public User login(String userId, String password) {
        try {
            return metroService.login(userId, password);
        } catch (Exception e) {
            System.out.println("❌ Login failed: " + e.getMessage());
            return null;
        }
    }

    @Override
    public boolean swipeIn(User user, String stationName) {
        try {
            return metroService.swipeIn(user, stationName);
        } catch (Exception e) {
            System.out.println("❌ Swipe In failed: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean swipeOut(User user, String stationName) {
        try {
            return metroService.swipeOut(user, stationName);
        } catch (Exception e) {
            System.out.println("❌ Swipe Out failed: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean recharge(User user, double amount, LocalDateTime timestamp) {
        try {
            return metroService.recharge(user, amount, timestamp);
        } catch (Exception e) {
            System.out.println("❌ Recharge failed: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Transaction> getTransactionHistory(String userId) {
        try {
            return metroService.getTransactionHistory(userId);
        } catch (Exception e) {
            System.out.println("❌ Could not fetch transactions: " + e.getMessage());
            return null;
        }
    }

    // ✅ Added method for stations
    @Override
    public List<String> getAllStations() {
        try {
            return metroService.getAllStations();
        } catch (Exception e) {
            System.out.println("❌ Could not fetch stations: " + e.getMessage());
            return null;
        }
    }
}
