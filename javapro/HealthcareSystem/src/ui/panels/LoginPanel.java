// src/ui/panels/LoginPanel.java
package ui.panels;

import ui.MainDashboard;
import ui.components.GradientPanel;
import ui.components.RoundedButton;

import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {
    private MainDashboard parent;

    public LoginPanel(MainDashboard parent) {
        this.parent = parent;
        setLayout(new BorderLayout());
        setBackground(new Color(0x0F0F23));

        GradientPanel bg = new GradientPanel(new Color(0x667eea), new Color(0x764ba2), new Color(0x8b5fbf));
        bg.setLayout(new BorderLayout());

        // CUSTOM GLASS CARD (NO INPUT BLOCK)
        JPanel glassCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Glass background
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.2f));
                g2.setColor(new Color(255, 255, 255, 40));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 28, 28);

                // Glass border
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
                g2.setStroke(new BasicStroke(2));
                g2.setColor(new Color(255, 255, 255, 180));
                g2.drawRoundRect(3, 3, getWidth()-7, getHeight()-7, 28, 28);

                g2.dispose();
            }
        };

        glassCard.setOpaque(false);
        glassCard.setLayout(new GridBagLayout());
        glassCard.setPreferredSize(new Dimension(440, 420));
        glassCard.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(18, 10, 18, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // LOGO
        JLabel logo = new JLabel("HEALTHCARE PRO", SwingConstants.CENTER);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 32));
        logo.setForeground(new Color(0xE0F7FA));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        glassCard.add(logo, gbc);

        // USERNAME
        gbc.gridwidth = 1; gbc.gridy++;
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        userLabel.setForeground(new Color(0xB2EBF2));
        gbc.gridx = 0;
        glassCard.add(userLabel, gbc);

        JTextField userField = new JTextField();
        userField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        userField.setForeground(new Color(0x263238));
        userField.setBackground(new Color(255, 255, 255, 220));
        userField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0x00BCD4), 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        userField.setPreferredSize(new Dimension(280, 48));
        gbc.gridx = 1;
        glassCard.add(userField, gbc);

        // PASSWORD
        gbc.gridx = 0; gbc.gridy++;
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        passLabel.setForeground(new Color(0xB2EBF2));
        glassCard.add(passLabel, gbc);

        JPasswordField passField = new JPasswordField();
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passField.setForeground(new Color(0x263238));
        passField.setBackground(new Color(255, 255, 255, 220));
        passField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0x00BCD4), 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        passField.setPreferredSize(new Dimension(280, 48));
        gbc.gridx = 1;
        glassCard.add(passField, gbc);

        // LOGIN BUTTON (VIBRANT TEAL → GREEN)
        gbc.gridwidth = 2; gbc.gridx = 0; gbc.gridy++;
        RoundedButton loginBtn = new RoundedButton("LOGIN NOW", new Color(0x00E5FF), new Color(0x00B8D4));
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        loginBtn.setForeground(new Color(0x0D47A1));  // Dark blue text
        loginBtn.addActionListener(e -> {
            String user = userField.getText().trim();
            String pass = new String(passField.getPassword()).trim();
            if ("admin".equals(user) && "1234".equals(pass)) {
                parent.showDashboard();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Invalid credentials!\nTry: admin / 1234",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });
        glassCard.add(loginBtn, gbc);

        // CENTER CARD
        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 100));
        centerWrapper.setOpaque(false);
        centerWrapper.add(glassCard);

        bg.add(centerWrapper, BorderLayout.CENTER);
        add(bg, BorderLayout.CENTER);
    }
}