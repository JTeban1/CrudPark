package com.java.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * Represents parking rates
 */
public class Rate {
    private Integer id;
    private String rateName;
    private BigDecimal hourlyRate;
    private BigDecimal fractionRate;
    private BigDecimal dailyCap;
    private Integer gracePeriodMinutes; // Default: 30 minutes
    private Boolean isActive;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private Integer vehicleType; // 0: car, 1: motorcycle, 2: truck

    // Constructors
    public Rate() {
    }

    public Rate(String rateName, BigDecimal hourlyRate, BigDecimal fractionRate,
                BigDecimal dailyCap, Integer gracePeriodMinutes, Integer vehicleType) {
        this.rateName = rateName;
        this.hourlyRate = hourlyRate;
        this.fractionRate = fractionRate;
        this.dailyCap = dailyCap;
        this.gracePeriodMinutes = gracePeriodMinutes;
        this.vehicleType = vehicleType;
        this.isActive = true;
        this.createdAt = OffsetDateTime.now();
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRateName() {
        return rateName;
    }

    public void setRateName(String rateName) {
        this.rateName = rateName;
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(BigDecimal hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public BigDecimal getFractionRate() {
        return fractionRate;
    }

    public void setFractionRate(BigDecimal fractionRate) {
        this.fractionRate = fractionRate;
    }

    public BigDecimal getDailyCap() {
        return dailyCap;
    }

    public void setDailyCap(BigDecimal dailyCap) {
        this.dailyCap = dailyCap;
    }

    public Integer getGracePeriodMinutes() {
        return gracePeriodMinutes;
    }

    public void setGracePeriodMinutes(Integer gracePeriodMinutes) {
        this.gracePeriodMinutes = gracePeriodMinutes;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Integer getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(Integer vehicleType) {
        this.vehicleType = vehicleType;
    }

    @Override
    public String toString() {
        return "Rate{" +
                "id=" + id +
                ", rateName='" + rateName + '\'' +
                ", hourlyRate=" + hourlyRate +
                ", vehicleType=" + vehicleType +
                '}';
    }
}
