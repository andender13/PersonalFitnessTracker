package com.mazur.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    private final String url;
    private final String username;
    private final String password;

    public ConnectionFactory() {
        this(requireEnv("DB_URL"), requireEnv("DB_USER"), requireEnv("DB_PASSWORD"));
    }

    public ConnectionFactory(String url, String username, String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }

    private static String requireEnv(String name) {
        String value = System.getenv(name);
        if (value == null || (value.isBlank() && !"DB_PASSWORD".equals(name))) {
            throw new IllegalStateException("Environment variable " + name + " is not set!");
        }
        return value;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}
