package com.wifitracker;

import com.wifitracker.model.Incident;
import com.wifitracker.model.Priority;
import com.wifitracker.model.Resolution;
import com.wifitracker.model.Status;
import com.wifitracker.model.Ticket;
import com.wifitracker.service.IncidentService;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * Console entry point for the Wi-Fi Network Monitoring and Incident Tracker.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final IncidentService incidentService = new IncidentService();

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=========================================");
        System.out.println(" Wi-Fi Network Monitoring & Incident Tracker");
        System.out.println("=========================================");

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> reportIncident();
                    case "2" -> viewAllIncidents();
                    case "3" -> viewIncidentsByStatus();
                    case "4" -> updateIncidentStatus();
                    case "5" -> updateIncidentPriority();
                    case "6" -> resolveTicket();
                    case "7" -> viewResolutionHistory();
                    case "0" -> {
                        running = false;
                        System.out.println("Exiting. Goodbye!");
                    }
                    default -> System.out.println("Invalid option, please try again.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Report new incident");
        System.out.println("2. View all incidents");
        System.out.println("3. View incidents by status");
        System.out.println("4. Update incident status");
        System.out.println("5. Update incident priority");
        System.out.println("6. Resolve a ticket");
        System.out.println("7. View resolution history");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void reportIncident() throws SQLException {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        System.out.print("Location (e.g. Building A - Floor 2): ");
        String location = scanner.nextLine();
        System.out.print("Reported by: ");
        String reportedBy = scanner.nextLine();
        System.out.print("Priority (LOW, MEDIUM, HIGH, CRITICAL): ");
        Priority priority = Priority.valueOf(scanner.nextLine().trim().toUpperCase());
        System.out.print("Assign to (technician/team): ");
        String assignedTo = scanner.nextLine();

        int incidentId = incidentService.reportIncident(title, description, location, reportedBy, priority, assignedTo);
        System.out.println("Incident logged successfully with ID: " + incidentId);
    }

    private static void viewAllIncidents() throws SQLException {
        List<Incident> incidents = incidentService.getAllIncidents();
        if (incidents.isEmpty()) {
            System.out.println("No incidents found.");
            return;
        }
        incidents.forEach(System.out::println);
    }

    private static void viewIncidentsByStatus() throws SQLException {
        System.out.print("Status (OPEN, IN_PROGRESS, RESOLVED, CLOSED): ");
        Status status = Status.valueOf(scanner.nextLine().trim().toUpperCase());
        List<Incident> incidents = incidentService.getIncidentsByStatus(status);
        if (incidents.isEmpty()) {
            System.out.println("No incidents with status " + status);
            return;
        }
        incidents.forEach(System.out::println);
    }

    private static void updateIncidentStatus() throws SQLException {
        System.out.print("Incident ID: ");
        int incidentId = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("New status (OPEN, IN_PROGRESS, RESOLVED, CLOSED): ");
        Status status = Status.valueOf(scanner.nextLine().trim().toUpperCase());

        boolean updated = incidentService.updateIncidentStatus(incidentId, status);
        System.out.println(updated ? "Status updated." : "Incident not found.");
    }

    private static void updateIncidentPriority() throws SQLException {
        System.out.print("Incident ID: ");
        int incidentId = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("New priority (LOW, MEDIUM, HIGH, CRITICAL): ");
        Priority priority = Priority.valueOf(scanner.nextLine().trim().toUpperCase());

        boolean updated = incidentService.updateIncidentPriority(incidentId, priority);
        System.out.println(updated ? "Priority updated." : "Incident not found.");
    }

    private static void resolveTicket() throws SQLException {
        System.out.print("Ticket ID: ");
        int ticketId = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Incident ID linked to this ticket: ");
        int incidentId = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Resolution notes: ");
        String notes = scanner.nextLine();
        System.out.print("Resolved by: ");
        String resolvedBy = scanner.nextLine();

        incidentService.resolveTicket(ticketId, incidentId, notes, resolvedBy);
        System.out.println("Ticket resolved and incident marked RESOLVED.");
    }

    private static void viewResolutionHistory() throws SQLException {
        System.out.print("View history for a specific ticket? (y/n): ");
        String choice = scanner.nextLine().trim().toLowerCase();

        List<Resolution> resolutions;
        if (choice.equals("y")) {
            System.out.print("Ticket ID: ");
            int ticketId = Integer.parseInt(scanner.nextLine().trim());
            resolutions = incidentService.getResolutionHistory(ticketId);
        } else {
            resolutions = incidentService.getAllResolutionHistory();
        }

        if (resolutions.isEmpty()) {
            System.out.println("No resolution history found.");
            return;
        }
        resolutions.forEach(System.out::println);
    }
}
