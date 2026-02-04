package service;

import java.sql.Connection;
import java.sql.DriverManager;

public class Db {
    private static Connection connection;

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(
                        "jdbc:postgresql://localhost:5432/online_shop",
                        "postgres",
                        "5432");
            }
        } catch (Exception e) { e.printStackTrace(); }
        return connection;
    }
}