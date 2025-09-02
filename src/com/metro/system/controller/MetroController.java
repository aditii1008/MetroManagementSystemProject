package com.metro.system.controller;

import com.metro.model.User;
import com.metro.model.Transaction;

import java.time.LocalDateTime;
import java.util.List;

public interface MetroController {
    
    // Authentication
    boolean signup(String userId, String name, String password, double initialBalance);
    User login(String userId, String password);

    
    boolean swipeIn(User user, String stationName);
    boolean swipeOut(User user, String stationName);

    // Wallet management
    boolean recharge(User user, double amount, LocalDateTime timestamp);

    // History
    List<Transaction> getTransactionHistory(String userId);
    List<String> getAllStations();
}
