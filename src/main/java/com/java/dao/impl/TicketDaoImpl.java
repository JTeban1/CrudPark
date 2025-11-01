package com.java.dao.impl;

import com.java.dao.TicketDao;
import com.java.model.Ticket;
import com.java.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

/**
 * PostgreSQL implementation of TicketDao
 */
public class TicketDaoImpl implements TicketDao {

    @Override
    public Integer save(Ticket ticket) {
        String sql = "INSERT INTO \"Tickets\" (\"Folio\", \"LicensePlate\", \"EntryDateTime\", " +
                     "\"EntryType\", \"EntryOperatorId\", \"QRCode\", \"VehicleType\") " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, ticket.getFolio());
            stmt.setString(2, ticket.getLicensePlate());
            stmt.setObject(3, ticket.getEntryDateTime());
            stmt.setInt(4, ticket.getEntryType());
            stmt.setInt(5, ticket.getEntryOperatorId());
            stmt.setString(6, ticket.getQrCode());
            stmt.setInt(7, ticket.getVehicleType());
            
            stmt.executeUpdate();
            
            ResultSet generatedKeys = stmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error saving ticket: " + e.getMessage());
        }
        
        return null;
    }

    @Override
    public Optional<Ticket> findById(Integer id) {
        String sql = "SELECT * FROM \"Tickets\" WHERE \"Id\" = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToTicket(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding ticket by ID: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    @Override
    public Optional<Ticket> findActiveByLicensePlate(String licensePlate) {
        String sql = "SELECT * FROM \"Tickets\" WHERE \"LicensePlate\" = ? AND \"ExitDateTime\" IS NULL " +
                     "ORDER BY \"EntryDateTime\" DESC LIMIT 1";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, licensePlate);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToTicket(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding active ticket: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    @Override
    public void updateExit(Ticket ticket) {
        String sql = "UPDATE \"Tickets\" SET \"ExitDateTime\" = ?, \"ExitOperatorId\" = ?, " +
                     "\"TotalMinutes\" = ? WHERE \"Id\" = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setObject(1, ticket.getExitDateTime());
            stmt.setInt(2, ticket.getExitOperatorId());
            stmt.setInt(3, ticket.getTotalMinutes());
            stmt.setInt(4, ticket.getId());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating ticket exit: " + e.getMessage());
        }
    }

    private Ticket mapResultSetToTicket(ResultSet rs) throws SQLException {
        Ticket ticket = new Ticket();
        ticket.setId(rs.getInt("Id"));
        ticket.setFolio(rs.getString("Folio"));
        ticket.setLicensePlate(rs.getString("LicensePlate"));
        
        java.sql.Timestamp entryDateTimeTs = rs.getTimestamp("EntryDateTime");
        if (entryDateTimeTs != null) {
            ticket.setEntryDateTime(entryDateTimeTs.toLocalDateTime());
        }
        
        java.sql.Timestamp exitDateTimeTs = rs.getTimestamp("ExitDateTime");
        if (exitDateTimeTs != null) {
            ticket.setExitDateTime(exitDateTimeTs.toLocalDateTime());
        }
        
        ticket.setEntryType(rs.getInt("EntryType"));
        ticket.setEntryOperatorId(rs.getInt("EntryOperatorId"));
        
        Integer exitOperatorId = rs.getInt("ExitOperatorId");
        if (!rs.wasNull()) {
            ticket.setExitOperatorId(exitOperatorId);
        }
        
        Integer totalMinutes = rs.getInt("TotalMinutes");
        if (!rs.wasNull()) {
            ticket.setTotalMinutes(totalMinutes);
        }
        
        Integer membershipId = rs.getInt("MembershipId");
        if (!rs.wasNull()) {
            ticket.setMembershipId(membershipId);
        }
        
        ticket.setQrCode(rs.getString("QRCode"));
        ticket.setVehicleType(rs.getInt("VehicleType"));
        
        return ticket;
    }
}
