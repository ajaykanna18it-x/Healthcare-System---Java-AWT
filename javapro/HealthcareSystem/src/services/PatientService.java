package services;

import db.DatabaseConnection;
import models.Patient;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientService {
    public List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM patients")) {
            while (rs.next()) {
                patients.add(new Patient(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("disease")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return patients;
    }

    public void addPatient(String name, int age, String disease) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                 "INSERT INTO patients (name, age, disease) VALUES (?, ?, ?)")) {
            ps.setString(1, name); ps.setInt(2, age); ps.setString(3, disease);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}