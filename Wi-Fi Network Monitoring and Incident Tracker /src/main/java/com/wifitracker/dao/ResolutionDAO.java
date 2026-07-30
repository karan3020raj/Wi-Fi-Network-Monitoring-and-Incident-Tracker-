package com.wifitracker.dao;

import com.wifitracker.model.Resolution;
import com.wifitracker.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class ResolutionDAO {

    public int createResolution(Resolution resolution) throws SQLException {
        String sql = "INSERT INTO resolutions (ticket_id, resolution_notes, resolved_by) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, resolution.getTicketId());
            ps.setString(2, resolution.getResolutionNotes());
            ps.setString(3, resolution.getResolvedBy());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        return -1;
    }

    public List<Resolution> getAllResolutions() throws SQLException {
        String sql = "SELECT * FROM resolutions ORDER BY resolved_at DESC";
        List<Resolution> resolutions = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                resolutions.add(mapRow(rs));
            }
        }
        return resolutions;
    }

    public List<Resolution> getResolutionsByTicketId(int ticketId) throws SQLException {
        String sql = "SELECT * FROM resolutions WHERE ticket_id = ? ORDER BY resolved_at DESC";
        List<Resolution> resolutions = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ticketId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    resolutions.add(mapRow(rs));
                }
            }
        }
        return resolutions;
    }

    private Resolution mapRow(ResultSet rs) throws SQLException {
        Resolution resolution = new Resolution();
        resolution.setResolutionId(rs.getInt("resolution_id"));
        resolution.setTicketId(rs.getInt("ticket_id"));
        resolution.setResolutionNotes(rs.getString("resolution_notes"));
        resolution.setResolvedBy(rs.getString("resolved_by"));

        Timestamp resolvedAt = rs.getTimestamp("resolved_at");
        if (resolvedAt != null) {
            resolution.setResolvedAt(resolvedAt.toLocalDateTime());
        }
        return resolution;
    }
}
