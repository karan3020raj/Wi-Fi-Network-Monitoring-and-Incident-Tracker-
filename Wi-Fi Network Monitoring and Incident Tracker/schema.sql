-- Wi-Fi Network Monitoring and Incident Tracker
-- Database Schema

CREATE DATABASE IF NOT EXISTS wifi_tracker_db;
USE wifi_tracker_db;

-- Stores each reported network incident
CREATE TABLE IF NOT EXISTS incidents (
    incident_id      INT AUTO_INCREMENT PRIMARY KEY,
    title            VARCHAR(150)   NOT NULL,
    description      TEXT,
    location         VARCHAR(100),
    reported_by      VARCHAR(100),
    priority         ENUM('LOW', 'MEDIUM', 'HIGH', 'CRITICAL') DEFAULT 'MEDIUM',
    status           ENUM('OPEN', 'IN_PROGRESS', 'RESOLVED', 'CLOSED') DEFAULT 'OPEN',
    created_at       DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at       DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Each incident gets a ticket for tracking
CREATE TABLE IF NOT EXISTS tickets (
    ticket_id        INT AUTO_INCREMENT PRIMARY KEY,
    incident_id      INT NOT NULL,
    assigned_to      VARCHAR(100),
    ticket_status    ENUM('OPEN', 'IN_PROGRESS', 'RESOLVED', 'CLOSED') DEFAULT 'OPEN',
    created_at       DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (incident_id) REFERENCES incidents(incident_id) ON DELETE CASCADE
);

-- Resolution history once an incident/ticket is resolved
CREATE TABLE IF NOT EXISTS resolutions (
    resolution_id    INT AUTO_INCREMENT PRIMARY KEY,
    ticket_id        INT NOT NULL,
    resolution_notes TEXT,
    resolved_by      VARCHAR(100),
    resolved_at      DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (ticket_id) REFERENCES tickets(ticket_id) ON DELETE CASCADE
);

-- Helpful indexes for reporting/analysis queries
CREATE INDEX idx_incidents_status ON incidents(status);
CREATE INDEX idx_incidents_priority ON incidents(priority);
CREATE INDEX idx_tickets_status ON tickets(ticket_status);
