package db;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;  // ← ADD THIS LINE
import java.util.Properties;

public class DatabaseConnection {
    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection == null || isConnectionClosed()) {  // ← SAFE CHECK
            try {
                Properties props = new Properties();
                try (FileInputStream fis = new FileInputStream("config.properties")) {
                    props.load(fis);
                }
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(
                    props.getProperty("db.url"),
                    props.getProperty("db.user"),
                    props.getProperty("db.password")
                );
                System.out.println("Database connected!");
            } catch (Exception e) {
                System.err.println("DB Error: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return connection;
    }

    // SAFE METHOD — No SQLException
    private static boolean isConnectionClosed() {
        if (connection == null) return true;
        try {
            return connection.isClosed();
        } catch (SQLException e) {
            return true; // Assume closed if error
        }
    }
}