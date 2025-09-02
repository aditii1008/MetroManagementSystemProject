package com.metro.system.util;

import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.SQLException;

public class DbConnectionUtil {

    private static final String URL = "jdbc:mysql://localhost:3306/metro_system?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";   
    private static final String PASSWORD = "admin"; 

    static {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
    }

    private DbConnectionUtil() {
        // private constructor to prevent instantiation
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("✅ Connected to DB: " + conn.getCatalog());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
