package com.isa.employeeapp.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Manages the connection to the MySQL database.
 * Ensures a single connection instance is used throughout the application.
 */
public class DatabaseConnection {

    // --- Database Credentials ---
    // IMPORTANT: Replace with your actual database URL, username, and password.
    private static final String DB_URL = "jdbc:mysql://localhost:3306/employee_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    private static Connection connection = null;

    /**
     * Private constructor to prevent instantiation.
     */
    private DatabaseConnection() {}

    /**
     * Returns a singleton instance of the database connection.
     * If a connection does not exist, it creates one.
     *
     * @return The active database connection.
     * @throws SQLException if a database access error occurs.
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Establishes the connection
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            } catch (SQLException e) {
                System.err.println("Database Connection Error: " + e.getMessage());
                // Re-throw the exception to be handled by the caller
                throw e;
            }
        }
        return connection;
    }

    /**
     * Closes the database connection if it is open.
     */
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null; // Set to null to allow for reconnection
            } catch (SQLException e) {
                System.err.println("Error closing database connection: " + e.getMessage());
            }
        }
    }
}
