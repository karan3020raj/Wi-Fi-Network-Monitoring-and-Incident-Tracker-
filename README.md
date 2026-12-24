# Wi-Fi Network Monitoring and Incident Tracker

A **Java console application** for monitoring Wi-Fi network incidents and managing support tickets, backed by **MySQL** through **JDBC**.

## Features

- Register and log in users, with role-based access (admin / user)
- Raise network incident tickets and track their status
- Assign, update, view and close tickets
- Dashboard with ticket statistics
- Database access through a DAO layer (`IncidentDAO`, `UserDAO`) with a shared `DBConnection` helper

## Tech stack

- Java (console application, `Main` entry point)
- JDBC with the MySQL Connector/J driver
- MySQL database (`wifi_monitoring`)

## How to run

1. Create the MySQL database and tables using the SQL in the project, and update the connection details in `DBConnection.java` if needed.
2. Open the project in IntelliJ IDEA or Eclipse, add the MySQL Connector/J jar to the classpath, and run `Main.java`.

## Author

Karan Raj — [github.com/karan3020raj](https://github.com/karan3020raj)
