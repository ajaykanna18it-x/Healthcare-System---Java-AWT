package services;

import db.DatabaseConnection;
import models.Doctor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorService {
    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM doctors")) {
            while (rs.next()) {
                doctors.add(new Doctor(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("specialization"),
                    rs.getInt("experience"),
                    rs.getString("contact"),
                    rs.getString("availability")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return doctors;
    }

    public void addDoctor(String name, String spec, int exp, String contact, String avail) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                 "INSERT INTO doctors (name, specialization, experience, contact, availability) VALUES (?, ?, ?, ?, ?)")) {
            ps.setString(1, name); ps.setString(2, spec); ps.setInt(3, exp);
            ps.setString(4, contact); ps.setString(5, avail);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}