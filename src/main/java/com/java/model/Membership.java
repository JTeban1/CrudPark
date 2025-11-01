package com.java.model;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

/**
 * Represents a parking membership/subscription
 */
public class Membership {
    private Integer id;
    private String clientName;
    private String email;
    private String phone;
    private String licensePlate;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Boolean isActive;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private Integer vehicleType; // 0: car, 1: motorcycle, 2: truck

    // Constructors
    public Membership() {
    }

    public Membership(String clientName, String email, String phone, String licensePlate,
                     LocalDateTime startDate, LocalDateTime endDate, Integer vehicleType) {
        this.clientName = clientName;
        this.email = email;
        this.phone = phone;
        this.licensePlate = licensePlate;
        this.startDate = startDate;
        this.endDate = endDate;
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

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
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

    /**
     * Check if membership is currently valid
     */
    public boolean isValid() {
        LocalDateTime now = LocalDateTime.now();
        return isActive && startDate.isBefore(now) && endDate.isAfter(now);
    }

    @Override
    public String toString() {
        return "Membership{" +
                "id=" + id +
                ", clientName='" + clientName + '\'' +
                ", licensePlate='" + licensePlate + '\'' +
                ", isActive=" + isActive +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                '}';
    }
}
