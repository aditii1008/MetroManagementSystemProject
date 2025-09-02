package com.metro.model;

import java.time.LocalDateTime;

public class Transaction {
    private int transactionId;
    private String userId;
    private String type;  // SWIPE_IN, SWIPE_OUT, RECHARGE, PENALTY
    private double amount;
    private String stationName;
    private LocalDateTime timestamp;

    public Transaction(String userId, String type, double amount, String stationName, LocalDateTime timestamp) {
        this.userId = userId;
        this.type = type;
        this.amount = amount;
        this.stationName = stationName;
        this.timestamp = timestamp;
    }

    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getStationName() { return stationName; }
    public void setStationName(String stationName) { this.stationName = stationName; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    @Override
    public String toString() {
        return "[" + timestamp + "] " + type +
                " at " + (stationName != null ? stationName : "N/A") +
                " | Amount: " + amount;
    }
}
