package com.java.model;

import java.time.LocalDateTime;

/**
 * Represents a parking ticket
 */
public class Ticket {
    private Integer id;
    private String folio;
    private String licensePlate;
    private LocalDateTime entryDateTime;
    private LocalDateTime exitDateTime;
    private Integer entryType; // 0: member, 1: guest
    private Integer entryOperatorId;
    private Integer exitOperatorId;
    private Integer totalMinutes;
    private Integer membershipId;
    private String qrCode;
    private Integer vehicleType; // 0: car, 1: motorcycle, 2: truck

    // Constructors
    public Ticket() {
    }

    public Ticket(String folio, String licensePlate, LocalDateTime entryDateTime,
                 Integer entryType, Integer entryOperatorId, String qrCode, Integer vehicleType) {
        this.folio = folio;
        this.licensePlate = licensePlate;
        this.entryDateTime = entryDateTime;
        this.entryType = entryType;
        this.entryOperatorId = entryOperatorId;
        this.qrCode = qrCode;
        this.vehicleType = vehicleType;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public LocalDateTime getEntryDateTime() {
        return entryDateTime;
    }

    public void setEntryDateTime(LocalDateTime entryDateTime) {
        this.entryDateTime = entryDateTime;
    }

    public LocalDateTime getExitDateTime() {
        return exitDateTime;
    }

    public void setExitDateTime(LocalDateTime exitDateTime) {
        this.exitDateTime = exitDateTime;
    }

    public Integer getEntryType() {
        return entryType;
    }

    public void setEntryType(Integer entryType) {
        this.entryType = entryType;
    }

    public Integer getEntryOperatorId() {
        return entryOperatorId;
    }

    public void setEntryOperatorId(Integer entryOperatorId) {
        this.entryOperatorId = entryOperatorId;
    }

    public Integer getExitOperatorId() {
        return exitOperatorId;
    }

    public void setExitOperatorId(Integer exitOperatorId) {
        this.exitOperatorId = exitOperatorId;
    }

    public Integer getTotalMinutes() {
        return totalMinutes;
    }

    public void setTotalMinutes(Integer totalMinutes) {
        this.totalMinutes = totalMinutes;
    }

    public Integer getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(Integer membershipId) {
        this.membershipId = membershipId;
    }

    public String getQrCode() {
        return qrCode;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
    }

    public Integer getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(Integer vehicleType) {
        this.vehicleType = vehicleType;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", folio='" + folio + '\'' +
                ", licensePlate='" + licensePlate + '\'' +
                ", entryDateTime=" + entryDateTime +
                '}';
    }
}
