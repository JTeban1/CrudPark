package com.java.dao;

import com.java.model.Rate;
import java.util.Optional;

/**
 * Data Access Object interface for Rate entity
 */
public interface RateDao {
    
    /**
     * Find rate by vehicle type
     */
    Optional<Rate> findByVehicleType(Integer vehicleType);
    
    /**
     * Find rate by ID
     */
    Optional<Rate> findById(Integer id);
    
    /**
     * Get active rate for vehicle type
     */
    Optional<Rate> getActiveRate(Integer vehicleType);
}
