package com.sms.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Central place that knows how to open a JDBC connection to MySQL.
 * Keeping this in one class means credentials/URL only need to be
 * changed in one place.
 */
public class DBConnection {

    // ---- EDIT THESE TO MATCH YOUR LOCAL MYSQL SETUP ----
    private static final String URL = "jdbc:mysql://localhost:3306/sms_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";
    // -----------------------------------------------------

    private static Connection connection;

    private DBConnection() {
        // private constructor -> utility class, never instantiated
    }

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC driver not found on classpath.", e);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to connect to database. Check DBConnection settings.", e);
        }
        return connection;
    }

    public static void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}
