package utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DataConnectionConfigure {
    private static String username = "postgres";
    private static String password = "1234";
    private static String url = "jdbc:postgresql://localhost:5432/user_db"; // 👈 add DB name

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(url, username, password);
        } catch (Exception exception) {
            System.out.println("Error during Establishing connection database");
            exception.printStackTrace(); // 👈 add this to see full error details
        }
        return null;
    }
}