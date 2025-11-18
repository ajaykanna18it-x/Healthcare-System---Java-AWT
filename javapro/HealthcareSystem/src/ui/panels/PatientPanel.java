package ui.panels;

import services.PatientService;
import ui.components.GradientPanel;
import ui.components.RoundedButton;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PatientPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public PatientPanel() {
        setLayout(new BorderLayout());

        GradientPanel bg = new GradientPanel(new Color(0xFF6B6B), new Color(0xFFA726), new Color(0xFF8A65));
        bg.setLayout(new BorderLayout());

        JLabel title = new JLabel("Patient Management", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));

        model = new DefaultTableModel(new String[]{"ID", "Name", "Age", "Disease"}, 0);
        table = new JTable(model);
        loadPatients();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JPanel form = new JPanel(new GridLayout(1, 4, 10, 10));
        form.setOpaque(false);
        form.setBorder(BorderFactory.createEmptyBorder(10, 50, 20, 50));
        JTextField[] fields = new JTextField[3];
        String[] labels = {"Name", "Age", "Disease"};
        for (int i = 0; i < 3; i++) {
            form.add(new JLabel(labels[i]));
            fields[i] = new JTextField();
            form.add(fields[i]);
        }

        RoundedButton addBtn = new RoundedButton("Add Patient", new Color(0xFF5722), new Color(0xE64A19));
        addBtn.addActionListener(e -> {
            new PatientService().addPatient(fields[0].getText(), Integer.parseInt(fields[1].getText()), fields[2].getText());
            loadPatients();
        });
        form.add(addBtn);

        bg.add(title, BorderLayout.NORTH);
        bg.add(scroll, BorderLayout.CENTER);
        bg.add(form, BorderLayout.SOUTH);
        add(bg);
    }

    private void loadPatients() {
        model.setRowCount(0);
        new PatientService().getAllPatients().forEach(p -> model.addRow(new Object[]{
            p.getId(), p.getName(), p.getAge(), p.getDisease()
        }));
    }
}