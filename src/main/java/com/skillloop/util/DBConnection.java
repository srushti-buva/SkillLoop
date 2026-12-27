package com.skillloop.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Creates JDBC connections using environment variables or db.properties. */
public final class DBConnection {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new IllegalStateException("db.properties not found");
            }
            PROPS.load(in);
            Class.forName(PROPS.getProperty("db.driver"));
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Database setup failed", e);
        }
    }

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(setting("DB_URL", "db.url"),
                setting("DB_USERNAME", "db.username"), setting("DB_PASSWORD", "db.password"));
    }

    private static String setting(String env, String key) {
        String value = System.getenv(env);
        return value != null ? value : PROPS.getProperty(key);
    }

    public static String getProperty(String key) {
        return PROPS.getProperty(key);
    }
}