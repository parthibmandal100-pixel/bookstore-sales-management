package com.bookstore.config;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DatabaseConnection {
    private static final Properties PROPERTIES = loadProperties();

    private DatabaseConnection() { }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream input = DatabaseConnection.class.getClassLoader()
                .getResourceAsStream("db.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (Exception e) {
            throw new IllegalStateException("Could not read db.properties: " + e.getMessage(), e);
        }
        return properties;
    }

    public static Connection getConnection() throws SQLException {
        String url = System.getenv().getOrDefault("BOOKSTORE_DB_URL",
                PROPERTIES.getProperty("db.url",
                "jdbc:mysql://localhost:3306/bookstore_db?serverTimezone=Asia/Kolkata"));
        String user = System.getenv().getOrDefault("BOOKSTORE_DB_USER",
                PROPERTIES.getProperty("db.username", "root"));
        String password = System.getenv().getOrDefault("BOOKSTORE_DB_PASSWORD",
                PROPERTIES.getProperty("db.password", ""));
        return DriverManager.getConnection(url, user, password);
    }
}
