package com.metro.model;

public class User {
    private String userId;
    private String name;       // ✅ Added
    private String password;
    private double balance;
    private String swipeInStation;

    public User(String userId, String name, String password, double balance) {
        this.userId = userId;
        this.name = name;      // ✅ Added
        this.password = password;
        this.balance = balance;
        this.swipeInStation = null;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }        // ✅ Added
    public void setName(String name) { this.name = name; } // ✅ Added

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public String getSwipeInStation() { return swipeInStation; }
    public void setSwipeInStation(String swipeInStation) { this.swipeInStation = swipeInStation; }
    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", balance=" + balance +
                ", swipeInStation=" + (swipeInStation == null ? "None" : swipeInStation) +
                '}';
    }
}
