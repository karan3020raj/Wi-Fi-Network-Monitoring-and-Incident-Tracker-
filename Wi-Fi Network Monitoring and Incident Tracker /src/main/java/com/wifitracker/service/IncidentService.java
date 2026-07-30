package com.wifitracker.service;

import com.wifitracker.dao.IncidentDAO;
import com.wifitracker.dao.ResolutionDAO;
import com.wifitracker.dao.TicketDAO;
import com.wifitracker.model.Incident;
import com.wifitracker.model.Priority;
import com.wifitracker.model.Resolution;
import com.wifitracker.model.Status;
import com.wifitracker.model.Ticket;

import java.sql.SQLException;
import java.util.List;

/**
 * Coordinates incident creation, ticketing, status tracking and resolution
 * logging across the DAO layer.
 */
public class IncidentService {

    private final IncidentDAO incidentDAO = new IncidentDAO();
    private final TicketDAO ticketDAO = new TicketDAO();
    private final ResolutionDAO resolutionDAO = new ResolutionDAO();

    /**
     * Logs a new incident and automatically opens a ticket for it.
     */
    public int reportIncident(String title, String description, String location,
                               String reportedBy, Priority priority, String assignedTo) throws SQLException {

        Incident incident = new Incident(title, description, location, reportedBy, priority);
        int incidentId = incidentDAO.createIncident(incident);

        Ticket ticket = new Ticket(incidentId, assignedTo);
        ticketDAO.createTicket(ticket);

        return incidentId;
    }

    public List<Incident> getAllIncidents() throws SQLException {
        return incidentDAO.getAllIncidents();
    }

    public List<Incident> getIncidentsByStatus(Status status) throws SQLException {
        return incidentDAO.getIncidentsByStatus(status);
    }

    public List<Ticket> getTicketsForIncident(int incidentId) throws SQLException {
        return ticketDAO.getTicketsByIncidentId(incidentId);
    }

    public boolean updateIncidentStatus(int incidentId, Status status) throws SQLException {
        return incidentDAO.updateStatus(incidentId, status);
    }

    public boolean updateIncidentPriority(int incidentId, Priority priority) throws SQLException {
        return incidentDAO.updatePriority(incidentId, priority);
    }

    /**
     * Marks a ticket resolved and records the resolution notes/history,
     * then syncs the parent incident's status.
     */
    public void resolveTicket(int ticketId, int incidentId, String notes, String resolvedBy) throws SQLException {
        Resolution resolution = new Resolution(ticketId, notes, resolvedBy);
        resolutionDAO.createResolution(resolution);

        ticketDAO.updateTicketStatus(ticketId, Status.RESOLVED);
        incidentDAO.updateStatus(incidentId, Status.RESOLVED);
    }

    public List<Resolution> getResolutionHistory(int ticketId) throws SQLException {
        return resolutionDAO.getResolutionsByTicketId(ticketId);
    }

    public List<Resolution> getAllResolutionHistory() throws SQLException {
        return resolutionDAO.getAllResolutions();
    }

    public boolean deleteIncident(int incidentId) throws SQLException {
        return incidentDAO.deleteIncident(incidentId);
    }
}
