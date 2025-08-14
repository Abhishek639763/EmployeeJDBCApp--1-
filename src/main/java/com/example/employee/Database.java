package com.example.employee;

import java.sql.*;
import java.util.Properties;
import java.io.InputStream;

public class Database {

    private static String url;
    private static String user;
    private static String password;
    private static String driver;

    static {
        loadConfig();
        try {
            if (driver != null && !driver.isBlank()) {
                Class.forName(driver);
            }
        } catch (ClassNotFoundException e) {
            System.err.println("Driver class not found: " + driver + " (continuing; JDBC 4 may auto-load)");
        }
    }

    private static void loadConfig() {
        // First read environment variables if present
        url = System.getenv().getOrDefault("DB_URL", null);
        user = System.getenv().getOrDefault("DB_USER", null);
        password = System.getenv().getOrDefault("DB_PASSWORD", null);
        driver = System.getenv().getOrDefault("DB_DRIVER", null);

        // Fallback to properties file in classpath
        try (InputStream in = Database.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in != null) {
                Properties props = new Properties();
                props.load(in);
                if (url == null || url.isBlank()) url = props.getProperty("db.url");
                if (user == null || user.isBlank()) user = props.getProperty("db.user");
                if (password == null || password.isBlank()) password = props.getProperty("db.password");
                if (driver == null || driver.isBlank()) driver = props.getProperty("db.driver");
            }
        } catch (Exception e) {
            System.err.println("Could not load db.properties: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        if (url == null || user == null) {
            throw new SQLException("DB configuration missing. Set env vars DB_URL, DB_USER, DB_PASSWORD or edit src/main/resources/db.properties");
        }
        return DriverManager.getConnection(url, user, password);
    }

    /** Initialize schema if not present */
    public static void initSchema() throws SQLException {
        String ddl;
        if (url != null && url.startsWith("jdbc:postgresql")) {
            ddl = "CREATE TABLE IF NOT EXISTS employees (" +
                  "id SERIAL PRIMARY KEY," +
                  "name VARCHAR(100) NOT NULL," +
                  "role VARCHAR(50) NOT NULL," +
                  "salary NUMERIC(10,2) NOT NULL" +
                  ")";
        } else {
            // default to MySQL/MariaDB flavor
            ddl = "CREATE TABLE IF NOT EXISTS employees (" +
                  "id INT AUTO_INCREMENT PRIMARY KEY," +
                  "name VARCHAR(100) NOT NULL," +
                  "role VARCHAR(50) NOT NULL," +
                  "salary DECIMAL(10,2) NOT NULL" +
                  ")";
        }
        try (Connection conn = getConnection();
             Statement st = conn.createStatement()) {
            st.executeUpdate(ddl);
        }
    }
}
