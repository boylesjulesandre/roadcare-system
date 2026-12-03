package com.roadcare.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DatabaseConnection {
    private static final String CONFIG_FILE = "/db.properties";

    private DatabaseConnection() {
    }

    public static Connection getConnection() throws SQLException {
        Properties properties = new Properties();

        try (InputStream input = DatabaseConnection.class.getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new SQLException(
                    "Database settings are missing. Copy db.properties.example to db.properties " +
                    "inside src/main/resources and update the username and password."
                );
            }
            properties.load(input);
        } catch (IOException ex) {
            throw new SQLException("Unable to read database settings.", ex);
        }

        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        if (url == null || username == null || password == null || password.equals("CHANGE_ME")) {
            throw new SQLException("Complete the database settings in src/main/resources/db.properties.");
        }

        return DriverManager.getConnection(url, username, password);
    }
}
