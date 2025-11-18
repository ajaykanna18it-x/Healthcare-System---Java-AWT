package ui.panels;

import services.DoctorService;
import services.PatientService;
import ui.components.GradientPanel;

import javax.swing.*;
import java.awt.*;

class GlassPanel extends JPanel {
    public GlassPanel() {
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();

        // Add translucent white background
        g2d.setColor(new Color(255, 255, 255, 50));
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

        // Add subtle border
        g2d.setColor(new Color(255, 255, 255, 100));
        g2d.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

        g2d.dispose();
    }
}

public class DashboardPanel extends JPanel {
    public DashboardPanel() {
        setLayout(new BorderLayout());

        GradientPanel mainPanel = new GradientPanel(new Color(0x667eea), new Color(0xf093fb), new Color(0xf5576c));
        mainPanel.setLayout(new BorderLayout());

        JLabel title = new JLabel("Dashboard Overview", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(40, 0, 30, 0));

        JPanel statsGrid = new JPanel(new GridLayout(2, 3, 30, 30));
        statsGrid.setOpaque(false);
        statsGrid.setBorder(BorderFactory.createEmptyBorder(50, 80, 50, 80));

        int doctors = new DoctorService().getAllDoctors().size();
        int patients = new PatientService().getAllPatients().size();

        statsGrid.add(createGlassStatCard("Doctors", String.valueOf(doctors), new Color(0x00D4AA)));
        statsGrid.add(createGlassStatCard("Patients", String.valueOf(patients), new Color(0xFF6B6B)));
        statsGrid.add(createGlassStatCard("Appointments", "24", new Color(0x4ECDC4)));
        statsGrid.add(createGlassStatCard("Revenue", "₹2.5L", new Color(0xFFE66D)));
        statsGrid.add(createGlassStatCard("Pending", "3", new Color(0xFeca57)));
        statsGrid.add(createGlassStatCard("Active", "15", new Color(0xA8E6CF)));

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(statsGrid, BorderLayout.CENTER);
        add(mainPanel);
    }

    private JPanel createGlassStatCard(String title, String value, Color accent) {
        GlassPanel card = new GlassPanel();
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(220, 140));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel icon = new JLabel(title.split(" ")[0], SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        icon.setForeground(accent);

        JLabel titleLabel;
        String[] parts = title.split(" ", 2);
        if (parts.length > 1) {
            titleLabel = new JLabel(parts[1], SwingConstants.CENTER);
        } else {
            titleLabel = new JLabel(title, SwingConstants.CENTER);
        }
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(Color.WHITE);

        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(accent.brighter());

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setOpaque(false);
        textPanel.add(titleLabel);
        textPanel.add(valueLabel);

        card.add(icon, BorderLayout.NORTH);
        card.add(textPanel, BorderLayout.CENTER);
        return card;
    }
}