package org.example.datasource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class MariaDbDataSource {
    private static final String HOST = "localhost";
    private static final int PORT = 3306;
    private static final String DB = "currencydb";

    private static final String USER = "root";
    private static final String PASSWORD = "4444";

    private static final String URL = String.format("jdbc:mariadb://%s:%d/%s", HOST, PORT, DB);

    static {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MariaDB JDBC driver not found: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
