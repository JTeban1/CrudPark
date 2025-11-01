package com.java.dao;

import com.java.model.Membership;
import java.util.Optional;

/**
 * Data Access Object interface for Membership entity
 */
public interface MembershipDao {
    
    /**
     * Find membership by license plate
     */
    Optional<Membership> findByLicensePlate(String licensePlate);
    
    /**
     * Find membership by ID
     */
    Optional<Membership> findById(Integer id);
    
    /**
     * Check if membership is valid
     */
    boolean isValid(String licensePlate);
    
    /**
     * Save membership to database
     */
    void save(Membership membership);
    
    /**
     * Update membership in database
     */
    void update(Membership membership);
}
