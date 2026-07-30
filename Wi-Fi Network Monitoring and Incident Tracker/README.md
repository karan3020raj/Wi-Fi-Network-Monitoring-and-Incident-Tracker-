# Wi-Fi Network Monitoring and Incident Tracker

A Java-based network monitoring and incident tracking system that records, monitors, and manages Wi-Fi network-related issues end-to-end — from ticket creation to resolution.

## Overview

This system helps IT/network teams stay on top of connectivity issues by providing a structured way to log incidents, assign priorities, track their status, and maintain a full resolution history for future reference and analysis.

## Features

- **Incident Logging** – Record network issues with relevant details as soon as they're reported.
- **Ticket Creation** – Generate tickets for each incident to track it through its lifecycle.
- **Priority Assignment** – Classify incidents by severity/priority for efficient triaging.
- **Status Tracking** – Monitor incident status (Open, In Progress, Resolved, Closed) in real time.
- **Resolution History** – Maintain a historical log of how incidents were resolved, useful for recurring issue analysis.
- **Reporting & Analysis** – Query stored data to identify patterns and improve overall network stability.

## Tech Stack

| Layer            | Technology |
|-------------------|------------|
| Application Logic | Java       |
| Database          | MySQL      |

## How It Works

1. A network incident is reported and logged into the system.
2. A ticket is automatically created and linked to the incident.
3. The incident is assigned a priority level based on its impact.
4. The status is updated as the incident moves through troubleshooting.
5. Once resolved, the resolution details are stored for historical reference.
6. Stored records can be queried/analyzed to support reporting and long-term network stability improvements.

## Getting Started

### Prerequisites
- JDK 17 or higher
- Maven
- MySQL Server

### Setup
```bash
# Clone the repository
git clone https://github.com/<your-username>/wifi-network-monitoring-tracker.git
cd wifi-network-monitoring-tracker

# Create the database schema
mysql -u <username> -p < schema.sql

# Configure your MySQL credentials
# Edit src/main/resources/db.properties (update username/password)

# Build the project (creates a runnable jar with all dependencies bundled)
mvn clean package

# Run it
java -jar target/wifi-network-monitoring-tracker-jar-with-dependencies.jar
```

## Project Structure
```
wifi-network-monitoring-tracker/
├── pom.xml
├── schema.sql                          # MySQL database schema
├── src/main/
│   ├── java/com/wifitracker/
│   │   ├── model/                      # Incident, Ticket, Resolution, Priority, Status
│   │   ├── dao/                        # JDBC data access layer (MySQL)
│   │   ├── service/                    # Business logic (IncidentService)
│   │   └── Main.java                   # Console application entry point
│   └── resources/
│       └── db.properties               # Database connection config
└── README.md
```

## Future Enhancements
- Web-based dashboard for real-time monitoring
- Automated alerts/notifications for high-priority incidents
- Integration with network monitoring APIs for auto-detection of outages

## Author
Karan
