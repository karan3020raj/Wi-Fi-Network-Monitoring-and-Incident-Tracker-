package com.wifitracker.model;

import java.time.LocalDateTime;

public class Resolution {
    private int resolutionId;
    private int ticketId;
    private String resolutionNotes;
    private String resolvedBy;
    private LocalDateTime resolvedAt;

    public Resolution() {
    }

    public Resolution(int ticketId, String resolutionNotes, String resolvedBy) {
        this.ticketId = ticketId;
        this.resolutionNotes = resolutionNotes;
        this.resolvedBy = resolvedBy;
    }

    public int getResolutionId() {
        return resolutionId;
    }

    public void setResolutionId(int resolutionId) {
        this.resolutionId = resolutionId;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public String getResolutionNotes() {
        return resolutionNotes;
    }

    public void setResolutionNotes(String resolutionNotes) {
        this.resolutionNotes = resolutionNotes;
    }

    public String getResolvedBy() {
        return resolvedBy;
    }

    public void setResolvedBy(String resolvedBy) {
        this.resolvedBy = resolvedBy;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }

    @Override
    public String toString() {
        return String.format("[Resolution #%d] Ticket #%d | Resolved by: %s | Notes: %s",
                resolutionId, ticketId, resolvedBy, resolutionNotes);
    }
}
