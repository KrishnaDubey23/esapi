package com.example.servlets;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtil {

    // Use in-memory DB for demo to avoid platform-specific file locking and unsupported flags
    private static final String JDBC_URL = "jdbc:h2:mem:esapi_demo;DB_CLOSE_DELAY=-1;MODE=MySQL";
    private static final String DB_USER = "sa";
    private static final String DB_PASS = "";

    static {
        try {
            initDatabase();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void initDatabase() throws SQLException, ClassNotFoundException {
        Class.forName("org.h2.Driver");
        try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
             Statement st = conn.createStatement()) {

        st.execute("CREATE TABLE IF NOT EXISTS users (" +
            "id INT AUTO_INCREMENT PRIMARY KEY," +
            "username VARCHAR(100) UNIQUE NOT NULL," +
            "password_hash VARCHAR(255) NOT NULL," +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");

            // Use MERGE so it inserts if missing
            PreparedStatement ps = conn.prepareStatement(
                "MERGE INTO users KEY(username) VALUES(?, ?)");
            ps.setString(1, "alice");
            ps.setString(2, "password123");
            ps.executeUpdate();
            ps.close();
        }
    }

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.h2.Driver");
        return DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
    }
}
