package com.metro.presentation;

import com.metro.system.controller.*;
import com.metro.model.Transaction;
import com.metro.model.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class MetroSystemApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final MetroController controller = new MetroControllerImpl();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Welcome to Metro System =====");
            System.out.println("1. Signup");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = getIntInput();

            switch (choice) {
                case 1 -> handleSignup();
                case 2 -> handleLogin();
                case 3 -> {
                    System.out.println("👋 Exiting... Thank you!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice. Try again!");
            }
        }
    }

    private static void handleSignup() {
        System.out.print("Enter User ID: ");
        String userId = scanner.next();

        System.out.print("Enter Name: ");
        String name = scanner.next();

        System.out.print("Enter Password: ");
        String password = scanner.next();

        System.out.print("Enter Initial Balance: ");
        double balance = getDoubleInput();

        boolean success = controller.signup(userId, name, password, balance);
        if (success) {
        	System.out.println("✅ Signup successful! Please login.");
        }
        
    }

    private static void handleLogin() {
        System.out.print("Enter User ID: ");
        String userId = scanner.next();

        System.out.print("Enter Password: ");
        String password = scanner.next();

        User user = controller.login(userId, password);
        if (user != null) {
            System.out.println("✅ Login successful! Welcome " + user.getName());
            userMenu(user);
        }
    }

    private static void userMenu(User user) {
        while (true) {
            System.out.println("\n===== Metro Menu =====");
            System.out.println("1. Swipe In");
            System.out.println("2. Swipe Out");
            System.out.println("3. Recharge Wallet");
            System.out.println("4. View Transaction History");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");

            int choice = getIntInput();

            switch (choice) {
                case 1 -> handleSwipeIn(user);
                case 2 -> handleSwipeOut(user);
                case 3 -> handleRecharge(user);
                case 4 -> handleTransactionHistory(user);
                case 5 -> {
                    System.out.println("👋 Logged out successfully!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }

    private static void handleSwipeIn(User user) {
        String station = chooseStation();
        if (station != null && controller.swipeIn(user, station)) {
            System.out.println("✅ Swipe In successful at " + station);
        }
    }

    private static void handleSwipeOut(User user) {
        String station = chooseStation();
        if (station != null && controller.swipeOut(user, station)) {
            System.out.println("✅ Swipe Out successful at " + station);
            System.out.println("💰 Remaining Balance: " + user.getBalance());
        }
    }

    private static void handleRecharge(User user) {
        System.out.print("Enter Recharge Amount: ");
        double amount = getDoubleInput();

        System.out.println("Enter Recharge Date & Time (numbers only):");
        System.out.print("Year (e.g., 2025): "); int year = getIntInput();
        System.out.print("Month (1-12): "); int month = getIntInput();
        System.out.print("Day (1-31): "); int day = getIntInput();
        System.out.print("Hour (0-23): "); int hour = getIntInput();
        System.out.print("Minute (0-59): "); int minute = getIntInput();
        LocalDateTime rechargeTime;
        
        try {
            rechargeTime = LocalDateTime.of(year, month, day, hour, minute);
        } catch (Exception e) { // you can narrow this to DateTimeException if you like
            System.out.println("❌ Invalid date/time entered: " + e.getMessage());
            return;
        }

        

        if (controller.recharge(user, amount, rechargeTime)) {
            System.out.println("✅ Recharge successful! New Balance: " + user.getBalance());
        }
    }

    private static void handleTransactionHistory(User user) {
        List<Transaction> transactions = controller.getTransactionHistory(user.getUserId());
        if (transactions != null && !transactions.isEmpty()) {
            System.out.println("\n===== Transaction History =====");
            transactions.forEach(System.out::println);
        } else {
            System.out.println("No transactions found.");
        }
    }

    // ===========================
    // 🚉 Helper: Choose Station
    // ===========================
    private static String chooseStation() {
        try {
            List<String> stations = controller.getAllStations();
            if (stations == null || stations.isEmpty()) {
                System.out.println("❌ No stations available.");
                return null;
            }

            System.out.println("\nAvailable Stations:");
            for (int i = 0; i < stations.size(); i++) {
                System.out.println((i + 1) + ". " + stations.get(i));
            }

            int choice = -1;
            while (choice < 1 || choice > stations.size()) {
                System.out.print("Enter choice: ");
                choice = getIntInput();
            }

            return stations.get(choice - 1);
        } catch (Exception e) {
            System.out.println("Error fetching stations: " + e.getMessage());
            return null;
        }
    }

    // ===========================
    // 🛠 Input Utilities
    // ===========================
    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.next().trim());
            } catch (NumberFormatException e) {
                System.out.print("❌ Invalid number. Try again: ");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.next().trim());
            } catch (NumberFormatException e) {
                System.out.print("❌ Invalid amount. Try again: ");
            }
        }
    }
}
