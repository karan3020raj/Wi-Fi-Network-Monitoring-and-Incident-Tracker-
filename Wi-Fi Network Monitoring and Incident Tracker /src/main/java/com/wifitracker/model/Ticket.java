package com.wifitracker.model;

import java.time.LocalDateTime;

public class Ticket {
    private int ticketId;
    private int incidentId;
    private String assignedTo;
    private Status ticketStatus;
    private LocalDateTime createdAt;

    public Ticket() {
    }

    public Ticket(int incidentId, String assignedTo) {
        this.incidentId = incidentId;
        this.assignedTo = assignedTo;
        this.ticketStatus = Status.OPEN;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public int getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(int incidentId) {
        this.incidentId = incidentId;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }

    public Status getTicketStatus() {
        return ticketStatus;
    }

    public void setTicketStatus(Status ticketStatus) {
        this.ticketStatus = ticketStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return String.format("[Ticket #%d] Incident #%d | Assigned to: %s | Status: %s",
                ticketId, incidentId, assignedTo, ticketStatus);
    }
}
