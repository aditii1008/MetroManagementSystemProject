package com.metro.persistence;

import com.metro.model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.metro.model.Transaction;
import com.metro.system.util.DbConnectionUtil;


import java.time.LocalDateTime;


public class MetroDaoImpl implements MetroDao {

	@Override
	public boolean signup(User user) throws SQLException {
	    String sql = "INSERT INTO users (id, name, password, balance, swipe_in_station) VALUES (?, ?, ?, ?, ?)";
	    
	    try (Connection conn = DbConnectionUtil.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        System.out.println("DEBUG Signup -> " 
	            + user.getUserId() + ", "
	            + user.getName() + ", "
	            + user.getPassword() + ", "
	            + user.getBalance());

	        stmt.setString(1, user.getUserId());              // id
	        stmt.setString(2, user.getName());                // name
	        stmt.setString(3, user.getPassword());            // password
	        stmt.setDouble(4, user.getBalance());             // balance
	        stmt.setString(5, user.getSwipeInStation());      // swipe_in_station (null initially)

	        int rows = stmt.executeUpdate();
	        return rows > 0;
	    }
	    catch (Exception e) {
	        System.out.println("❌ Signup failed (DAO): " + e.getMessage());
	        return false;
	    }
	    
	}


    @Override
    public User login(String userId, String password) throws Exception {
        try (Connection con = DbConnectionUtil.getConnection()) {
            String query = "SELECT * FROM users WHERE id = ? AND password = ?";
            try (PreparedStatement ps = con.prepareStatement(query)) {
                ps.setString(1, userId);
                ps.setString(2, password);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        User u = new User(
                                rs.getString("id"),
                                rs.getString("name"),
                                rs.getString("password"),
                                rs.getDouble("balance")
                        );
                        u.setSwipeInStation(rs.getString("swipe_in_station"));
                        return u;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public User getUserById(String userId) throws Exception {
        try (Connection con = DbConnectionUtil.getConnection()) {
            String query = "SELECT * FROM users WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(query)) {
                ps.setString(1, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        User u = new User(
                                rs.getString("id"),
                                rs.getString("name"),
                                rs.getString("password"),
                                rs.getDouble("balance")
                        );
                        u.setSwipeInStation(rs.getString("swipe_in_station"));
                        return u;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public boolean updateUser(User user) throws Exception {
        try (Connection con = DbConnectionUtil.getConnection()) {
            String query = "UPDATE users SET name=?, password=?, balance=?, swipe_in_station=? WHERE id=?";
            try (PreparedStatement ps = con.prepareStatement(query)) {
                ps.setString(1, user.getName());
                ps.setString(2, user.getPassword());
                ps.setDouble(3, user.getBalance());
                ps.setString(4, user.getSwipeInStation());
                ps.setString(5, user.getUserId());
                return ps.executeUpdate() > 0;
            }
        }
    }

    @Override
    public boolean addTransaction(Transaction txn) throws Exception {
        // We follow your existing metro_transactions schema with swipe_in/out columns.
        // For RECHARGE we store the timestamp in swipe_in_time (as a general timestamp holder).
        String sql = "INSERT INTO metro_transactions " +
                     "(user_id, swipe_in_station, swipe_in_time, swipe_out_station, swipe_out_time, fare_charged) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DbConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, txn.getUserId());

            switch (txn.getType()) {
                case "SWIPE_IN":
                    ps.setString(2, txn.getStationName());
                    ps.setTimestamp(3, Timestamp.valueOf(txn.getTimestamp()));
                    ps.setNull(4, Types.VARCHAR);
                    ps.setNull(5, Types.TIMESTAMP);
                    ps.setDouble(6, 0.0); // no fare at swipe-in
                    break;

                case "SWIPE_OUT": // includes normal fare or penalty amount
                    ps.setNull(2, Types.VARCHAR);
                    ps.setNull(3, Types.TIMESTAMP);
                    ps.setString(4, txn.getStationName());
                    ps.setTimestamp(5, Timestamp.valueOf(txn.getTimestamp()));
                    ps.setDouble(6, txn.getAmount());
                    break;

                case "RECHARGE":
                    // No station columns; store user-provided timestamp in swipe_in_time for consistency
                    ps.setNull(2, Types.VARCHAR);
                    ps.setTimestamp(3, Timestamp.valueOf(txn.getTimestamp()));
                    ps.setNull(4, Types.VARCHAR);
                    ps.setNull(5, Types.TIMESTAMP);
                    ps.setDouble(6, txn.getAmount()); // positive recharge amount
                    break;

                default:
                    throw new IllegalArgumentException("Unsupported transaction type: " + txn.getType());
            }

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Transaction> getTransactionsByUser(String userId) throws Exception {
        List<Transaction> txns = new ArrayList<>();
        String query = "SELECT * FROM metro_transactions WHERE user_id=? ORDER BY transaction_id DESC";

        try (Connection con = DbConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String inStation  = rs.getString("swipe_in_station");
                    Timestamp inTime  = rs.getTimestamp("swipe_in_time");
                    String outStation = rs.getString("swipe_out_station");
                    Timestamp outTime = rs.getTimestamp("swipe_out_time");
                    double fare       = rs.getDouble("fare_charged"); // ✅ numeric, not string

                    String type;
                    String stationName;
                    LocalDateTime when;

                    if (inStation != null && inTime != null) {
                        type = "SWIPE_IN";
                        stationName = inStation;
                        when = inTime.toLocalDateTime();
                    } else if (outStation != null && outTime != null) {
                        type = "SWIPE_OUT";
                        stationName = outStation;
                        when = outTime.toLocalDateTime();
                    } else {
                        // Both station columns are null → treat as RECHARGE (we stored its ts in swipe_in_time)
                        type = "RECHARGE";
                        stationName = null;
                        when = (inTime != null) ? inTime.toLocalDateTime()
                                : (outTime != null ? outTime.toLocalDateTime() : LocalDateTime.now());
                    }

                    Transaction txn = new Transaction(
                            rs.getString("user_id"),
                            type,
                            fare,
                            stationName,
                            when
                    );
                    txn.setTransactionId(rs.getInt("transaction_id"));
                    txns.add(txn);
                }
            }
        }

        return txns;
    }

    @Override
    public int getStationPosition(String stationName) throws Exception {
        try (Connection con = DbConnectionUtil.getConnection()) {
            String query = "SELECT position FROM stations WHERE name=?";
            try (PreparedStatement ps = con.prepareStatement(query)) {
                ps.setString(1, stationName);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) return rs.getInt("position");
                }
            }
        }
        throw new Exception("Station not found: " + stationName);
    }
    
    @Override
    public List<String> getAllStations() {
        List<String> stations = new ArrayList<>();
        String query = "SELECT name FROM stations ORDER BY position";

        try (Connection con = DbConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                stations.add(rs.getString("name"));
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching stations: " + e.getMessage());
        }

        return stations;
    }


}
