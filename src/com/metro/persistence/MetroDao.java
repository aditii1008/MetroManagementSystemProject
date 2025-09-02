package com.metro.persistence;

import com.metro.model.User;
import com.metro.model.Transaction;
import java.util.List;

public interface MetroDao {
	
	List<String> getAllStations();
    
    boolean signup(User user) throws Exception;
    User login(String userId, String password) throws Exception;

    
    User getUserById(String userId) throws Exception;
    boolean updateUser(User user) throws Exception;

    
    boolean addTransaction(Transaction txn) throws Exception;
    List<Transaction> getTransactionsByUser(String userId) throws Exception;

    
    int getStationPosition(String stationName) throws Exception;
}
