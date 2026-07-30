package com.wifitracker.dao;

import com.wifitracker.model.Status;
import com.wifitracker.model.Ticket;
import com.wifitracker.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

    public int createTicket(Ticket ticket) throws SQLException {
        String sql = "INSERT INTO tickets (incident_id, assigned_to, ticket_status) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, ticket.getIncidentId());
            ps.setString(2, ticket.getAssignedTo());
            ps.setString(3, ticket.getTicketStatus().name());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        return -1;
    }

    public List<Ticket> getAllTickets() throws SQLException {
        String sql = "SELECT * FROM tickets ORDER BY created_at DESC";
        List<Ticket> tickets = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                tickets.add(mapRow(rs));
            }
        }
        return tickets;
    }

    public Ticket getTicketById(int ticketId) throws SQLException {
        String sql = "SELECT * FROM tickets WHERE ticket_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ticketId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public List<Ticket> getTicketsByIncidentId(int incidentId) throws SQLException {
        String sql = "SELECT * FROM tickets WHERE incident_id = ? ORDER BY created_at DESC";
        List<Ticket> tickets = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, incidentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    tickets.add(mapRow(rs));
                }
            }
        }
        return tickets;
    }

    public boolean updateTicketStatus(int ticketId, Status status) throws SQLException {
        String sql = "UPDATE tickets SET ticket_status = ? WHERE ticket_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status.name());
            ps.setInt(2, ticketId);
            return ps.executeUpdate() > 0;
        }
    }

    private Ticket mapRow(ResultSet rs) throws SQLException {
        Ticket ticket = new Ticket();
        ticket.setTicketId(rs.getInt("ticket_id"));
        ticket.setIncidentId(rs.getInt("incident_id"));
        ticket.setAssignedTo(rs.getString("assigned_to"));
        ticket.setTicketStatus(Status.valueOf(rs.getString("ticket_status")));

        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            ticket.setCreatedAt(createdAt.toLocalDateTime());
        }
        return ticket;
    }
}
