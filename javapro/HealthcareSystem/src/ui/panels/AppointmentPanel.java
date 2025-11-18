package ui.panels;

import services.DoctorService;
import services.PatientService;
import ui.components.GradientPanel;
import ui.components.RoundedButton;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.HashMap;

public class AppointmentPanel extends JPanel {
    private JComboBox<String> patientCombo, doctorCombo;
    private JTextField dateField, notesField;
    private JTextArea displayArea;
    private HashMap<String, Integer> patientMap = new HashMap<>();
    private HashMap<String, Integer> doctorMap = new HashMap<>();

    public AppointmentPanel() {
        setLayout(new BorderLayout());

        GradientPanel bg = new GradientPanel(new Color(0x2EC4B6), new Color(0xE0F2F1), new Color(0xA8DADC));
        bg.setLayout(new BorderLayout());

        JLabel title = new JLabel("Appointment Management", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(new Color(0x006D77));
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        form.setOpaque(false);

        form.add(new JLabel("Patient:"));
        patientCombo = new JComboBox<>();
        form.add(patientCombo);

        form.add(new JLabel("Doctor:"));
        doctorCombo = new JComboBox<>();
        form.add(doctorCombo);

        form.add(new JLabel("Date (YYYY-MM-DD):"));
        dateField = new JTextField();
        form.add(dateField);

        form.add(new JLabel("Notes:"));
        notesField = new JTextField();
        form.add(notesField);

        RoundedButton bookBtn = new RoundedButton("Book Appointment", new Color(0x2EC4B6), new Color(0x26A69A));
        bookBtn.addActionListener(e -> bookAppointment());
        form.add(bookBtn);

        RoundedButton viewBtn = new RoundedButton("View All", new Color(0x66BB6A), new Color(0x558B2F));
        viewBtn.addActionListener(e -> viewAppointments());
        form.add(viewBtn);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 14));

        bg.add(title, BorderLayout.NORTH);
        bg.add(form, BorderLayout.CENTER);
        bg.add(new JScrollPane(displayArea), BorderLayout.SOUTH);
        add(bg);

        loadCombos();
    }

    private void loadCombos() {
        new PatientService().getAllPatients().forEach(p -> {
            String label = p.getId() + " - " + p.getName();
            patientCombo.addItem(label);
            patientMap.put(label, p.getId());
        });

        new DoctorService().getAllDoctors().forEach(d -> {
            String label = d.getId() + " - " + d.getName();
            doctorCombo.addItem(label);
            doctorMap.put(label, d.getId());
        });
    }

    private void bookAppointment() {
        try (Connection c = db.DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                 "INSERT INTO appointments (patient_id, doctor_id, appointment_date, notes) VALUES (?, ?, ?, ?)")) {
            ps.setInt(1, patientMap.get(patientCombo.getSelectedItem()));
            ps.setInt(2, doctorMap.get(doctorCombo.getSelectedItem()));
            ps.setString(3, dateField.getText());
            ps.setString(4, notesField.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Appointment booked!");
            viewAppointments();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void viewAppointments() {
        displayArea.setText("");
        try (Connection c = db.DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(
                 "SELECT a.id, p.name AS patient, d.name AS doctor, a.appointment_date, a.notes " +
                 "FROM appointments a JOIN patients p ON a.patient_id = p.id JOIN doctors d ON a.doctor_id = d.id")) {
            while (rs.next()) {
                displayArea.append(String.format(
                    "ID: %d | %s → %s | %s | %s\n",
                    rs.getInt("id"), rs.getString("patient"),
                    rs.getString("doctor"), rs.getDate("appointment_date"),
                    rs.getString("notes")
                ));
            }
        } catch (Exception ex) {
            displayArea.setText("Error: " + ex.getMessage());
        }
    }
}