package com.metro.service;

import com.metro.model.User;
import com.metro.model.Transaction;
import java.time.LocalDateTime;
import java.util.List;

public interface MetroService {

    // User management
    boolean signup(String userId, String name, String password, double initialBalance) throws Exception;
    User login(String userId, String password) throws Exception;

    
    boolean swipeIn(User user, String stationName) throws Exception;
    boolean swipeOut(User user, String stationName) throws Exception;

    // Wallet management
    boolean recharge(User user, double amount, LocalDateTime timestamp) throws Exception;

    // History
    List<Transaction> getTransactionHistory(String userId) throws Exception;
    List<String> getAllStations();
}
