package db;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void initialize() {
        Connection conn = null;
        Statement stmt = null;
        try {
            conn = DatabaseConnection.getConnection();  // DO NOT USE try-with-resources
            stmt = conn.createStatement();

            String doctors = """
                CREATE TABLE IF NOT EXISTS doctors (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(100) NOT NULL,
                    specialization VARCHAR(100),
                    experience INT,
                    contact VARCHAR(20),
                    availability VARCHAR(50),
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """;

            String patients = """
                CREATE TABLE IF NOT EXISTS patients (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(100),
                    age INT,
                    disease VARCHAR(100),
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """;

            String appointments = """
                CREATE TABLE IF NOT EXISTS appointments (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    patient_id INT,
                    doctor_id INT,
                    appointment_date DATE,
                    notes VARCHAR(255),
                    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE,
                    FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE
                )
                """;

            stmt.execute(doctors);
            stmt.execute(patients);
            stmt.execute(appointments);

            System.out.println("All tables created/verified successfully!");

        } catch (Exception e) {
            System.err.println("DB Init Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // DO NOT CLOSE stmt or conn here — let getConnection() manage it
            try { if (stmt != null) stmt.close(); } catch (Exception e) {}
            // DO NOT close conn
        }
    }
}