package com.klescevg.currencyexchange.db;

import java.io.FileNotFoundException;
import java.net.URL;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionManager {
    private static final String DB_RESOURCE = "database/currency_exchange.db";
    private static final String DB_URL;

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        DB_URL = "jdbc:sqlite:" + getPathToDatabase() + "?foreign_keys=on";
    }

    private ConnectionManager() {}

    private static Path getPathToDatabase() {
        try {
            ClassLoader classLoader = ConnectionManager.class.getClassLoader();
            URL url = classLoader.getResource(DB_RESOURCE);

            if (url == null) {
                throw new FileNotFoundException("File not found: " + DB_RESOURCE);
            }

            return Path.of(url.toURI());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }
}
