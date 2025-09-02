package com.metro.model;

public class MetroCard {  // or Card if you named it Card

    private double balance;
    private Station swipeInStation;

    // Constructor accepting balance only, swipeInStation can be null initially
    public MetroCard(double balance) {
        this.balance = balance;
        this.swipeInStation = null;
    }

    // Optional constructor with both balance and swipeInStation
    public MetroCard(double balance, Station swipeInStation) {
        this.balance = balance;
        this.swipeInStation = swipeInStation;
    }

    // Getters and setters
    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Station getSwipeInStation() {
        return swipeInStation;
    }

    public void setSwipeInStation(Station swipeInStation) {
        this.swipeInStation = swipeInStation;
    }
}
