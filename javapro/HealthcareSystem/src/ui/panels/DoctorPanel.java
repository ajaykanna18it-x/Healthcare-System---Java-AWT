package ui.panels;

import services.DoctorService;
import ui.components.GradientPanel;
import ui.components.RoundedButton;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DoctorPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public DoctorPanel() {
        setLayout(new BorderLayout());

        GradientPanel bg = new GradientPanel(new Color(0x00B4D8), new Color(0x00F5D4), new Color(0x0099CC));
        bg.setLayout(new BorderLayout());

        JLabel title = new JLabel("Doctor Management", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));

        model = new DefaultTableModel(new String[]{"ID", "Name", "Specialization", "Exp", "Contact", "Availability"}, 0);
        table = new JTable(model);
        loadDoctors();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JPanel form = new JPanel(new GridLayout(1, 6, 10, 10));
        form.setOpaque(false);
        form.setBorder(BorderFactory.createEmptyBorder(10, 50, 20, 50));
        JTextField[] fields = new JTextField[5];
        String[] labels = {"Name", "Specialization", "Experience", "Contact", "Availability"};
        for (int i = 0; i < 5; i++) {
            form.add(new JLabel(labels[i]));
            fields[i] = new JTextField();
            form.add(fields[i]);
        }

        RoundedButton addBtn = new RoundedButton("Add Doctor", new Color(0x4CAF50), new Color(0x45a049));
        addBtn.addActionListener(e -> {
            new DoctorService().addDoctor(
                fields[0].getText(), fields[1].getText(),
                Integer.parseInt(fields[2].getText()), fields[3].getText(), fields[4].getText()
            );
            loadDoctors();
        });
        form.add(addBtn);

        bg.add(title, BorderLayout.NORTH);
        bg.add(scroll, BorderLayout.CENTER);
        bg.add(form, BorderLayout.SOUTH);
        add(bg);
    }

    private void loadDoctors() {
        model.setRowCount(0);
        new DoctorService().getAllDoctors().forEach(d -> model.addRow(new Object[]{
            d.getId(), d.getName(), d.getSpecialization(), d.getExperience(), d.getContact(), d.getAvailability()
        }));
    }
}