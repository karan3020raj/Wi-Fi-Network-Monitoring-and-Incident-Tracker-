package com.wifitracker.dao;

import com.wifitracker.model.Incident;
import com.wifitracker.model.Priority;
import com.wifitracker.model.Status;
import com.wifitracker.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class IncidentDAO {

    public int createIncident(Incident incident) throws SQLException {
        String sql = "INSERT INTO incidents (title, description, location, reported_by, priority, status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, incident.getTitle());
            ps.setString(2, incident.getDescription());
            ps.setString(3, incident.getLocation());
            ps.setString(4, incident.getReportedBy());
            ps.setString(5, incident.getPriority().name());
            ps.setString(6, incident.getStatus().name());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        return -1;
    }

    public List<Incident> getAllIncidents() throws SQLException {
        String sql = "SELECT * FROM incidents ORDER BY created_at DESC";
        List<Incident> incidents = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                incidents.add(mapRow(rs));
            }
        }
        return incidents;
    }

    public Incident getIncidentById(int incidentId) throws SQLException {
        String sql = "SELECT * FROM incidents WHERE incident_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, incidentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public List<Incident> getIncidentsByStatus(Status status) throws SQLException {
        String sql = "SELECT * FROM incidents WHERE status = ? ORDER BY created_at DESC";
        List<Incident> incidents = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status.name());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    incidents.add(mapRow(rs));
                }
            }
        }
        return incidents;
    }

    public boolean updateStatus(int incidentId, Status status) throws SQLException {
        String sql = "UPDATE incidents SET status = ? WHERE incident_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status.name());
            ps.setInt(2, incidentId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updatePriority(int incidentId, Priority priority) throws SQLException {
        String sql = "UPDATE incidents SET priority = ? WHERE incident_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, priority.name());
            ps.setInt(2, incidentId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteIncident(int incidentId) throws SQLException {
        String sql = "DELETE FROM incidents WHERE incident_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, incidentId);
            return ps.executeUpdate() > 0;
        }
    }

    private Incident mapRow(ResultSet rs) throws SQLException {
        Incident incident = new Incident();
        incident.setIncidentId(rs.getInt("incident_id"));
        incident.setTitle(rs.getString("title"));
        incident.setDescription(rs.getString("description"));
        incident.setLocation(rs.getString("location"));
        incident.setReportedBy(rs.getString("reported_by"));
        incident.setPriority(Priority.valueOf(rs.getString("priority")));
        incident.setStatus(Status.valueOf(rs.getString("status")));

        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            incident.setCreatedAt(createdAt.toLocalDateTime());
        }
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            incident.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        return incident;
    }
}
