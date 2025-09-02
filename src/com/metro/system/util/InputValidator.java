

package com.metro.system.util;

public class InputValidator {

    private InputValidator() {}

    public static boolean isValidUserId(String userId) {
        return userId != null && !userId.trim().isEmpty();
    }
    
    public static boolean isValidUserName(String userName) {
        return userName != null && !userName.trim().isEmpty() && userName.matches("[A-Za-z ]{3,50}");
        // User Name: alphabets and spaces, 3 to 50 characters
    }

    public static boolean isValidStationName(String stationName) {
        return stationName != null && !stationName.trim().isEmpty();
    }

    public static boolean isValidBalance(double balance) {
        return balance >= 100.0;
    }
    
    public static boolean hasMinimumBalanceForSwipeIn(double balance) {
        return balance >= 20.0;
        // Minimum balance Rs 20 required to swipe in
    }
    
    public static boolean isValidTransactionId(String transactionId) {
        return transactionId != null && transactionId.matches("\\d+");
        // Transaction ID: numeric string
    }

    public static boolean isValidDateTime(String dateTime) {
        // Basic check for datetime format yyyy-MM-dd HH:mm:ss (can be improved with parsing)
        return dateTime != null && dateTime.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}");
    }

    public static boolean isValidFare(double fare) {
        return fare >= 0;
        // Fare cannot be negative
    }

    // Add more validation methods as needed
}
