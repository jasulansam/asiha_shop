package service;

import java.sql.Connection;
import java.sql.DriverManager;

public class Db {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/online_shop";
    private static final String USER = "postgres";
    private static final String PASSWORD = "5432";

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL Driver not found");
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("DB connection failed");
        }
    }
}
