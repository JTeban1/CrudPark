package com.java.service;

import com.java.dao.RateDao;
import com.java.dao.impl.RateDaoImpl;
import com.java.model.Rate;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Optional;

/**
 * Service for parking rate calculation
 */
public class RateCalculationService {
    
    private final RateDao rateDao;
    private static final int GRACE_PERIOD_MINUTES = 30;
    
    public RateCalculationService() {
        this.rateDao = new RateDaoImpl();
    }
    
    /**
     * Calculate parking fee based on vehicle type and duration
     * @param vehicleType Vehicle type (0: car, 1: motorcycle, 2: truck)
     * @param totalMinutes Total parking duration in minutes
     * @return BigDecimal fee amount, null if rate not found
     */
    public BigDecimal calculateFee(Integer vehicleType, Integer totalMinutes) {
        if (totalMinutes == null || totalMinutes <= 0) {
            return BigDecimal.ZERO;
        }
        
        // Check grace period (30 minutes)
        if (totalMinutes <= GRACE_PERIOD_MINUTES) {
            return BigDecimal.ZERO;
        }
        
        Optional<Rate> rate = rateDao.getActiveRate(vehicleType);
        if (rate.isEmpty()) {
            return null;
        }
        
        Rate parkingRate = rate.get();
        int minutesAfterGrace = totalMinutes - GRACE_PERIOD_MINUTES;
        
        // Calculate based on hourly rate and fraction rate
        int hours = minutesAfterGrace / 60;
        int remainingMinutes = minutesAfterGrace % 60;
        
        BigDecimal fee = BigDecimal.ZERO;
        
        // Add hourly charges
        if (hours > 0) {
            fee = parkingRate.getHourlyRate().multiply(BigDecimal.valueOf(hours));
        }
        
        // Add fraction rate for remaining minutes
        if (remainingMinutes > 0) {
            fee = fee.add(parkingRate.getFractionRate());
        }
        
        // Apply daily cap if necessary
        if (fee.compareTo(parkingRate.getDailyCap()) > 0) {
            fee = parkingRate.getDailyCap();
        }
        
        return fee.setScale(2, RoundingMode.HALF_UP);
    }
    
    /**
     * Get grace period in minutes
     */
    public Integer getGracePeriod(Integer vehicleType) {
        Optional<Rate> rate = rateDao.getActiveRate(vehicleType);
        return rate.map(Rate::getGracePeriodMinutes).orElse(GRACE_PERIOD_MINUTES);
    }
    
    /**
     * Check if parking is free (within grace period)
     */
    public boolean isFreeParking(Integer vehicleType, Integer totalMinutes) {
        Integer gracePeriod = getGracePeriod(vehicleType);
        return totalMinutes <= gracePeriod;
    }
}
