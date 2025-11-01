package com.java.dao;

import com.java.model.Operator;
import java.util.Optional;

/**
 * Data Access Object interface for Operator entity
 */
public interface OperatorDao {
    
    /**
     * Find operator by username
     */
    Optional<Operator> findByUsername(String username);
    
    /**
     * Find operator by ID
     */
    Optional<Operator> findById(Integer id);
    
    /**
     * Check if operator is active
     */
    boolean isActive(Integer operatorId);
    
    /**
     * Verify operator credentials
     */
    boolean verifyCredentials(String username, String password);
}
