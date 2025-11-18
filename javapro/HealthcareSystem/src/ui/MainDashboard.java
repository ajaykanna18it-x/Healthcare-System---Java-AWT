package ui;

import db.DatabaseInitializer;
import ui.panels.*;
import ui.components.GradientPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MainDashboard extends JFrame {
    private static final String LOGIN = "Login";
    private static final String DASHBOARD = "Dashboard";
    private static final String DOCTOR = "Doctor";
    private static final String PATIENT = "Patient";
    private static final String APPOINTMENT = "Appointments";

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JPanel sidebar;
    private JLabel clockLabel;

    public MainDashboard() {
        initializeWindow();
        initializeComponents();
        startClock();
        showLogin();
    }

    private void initializeWindow() {
        setTitle("Healthcare Pro");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1300, 750);
        setMinimumSize(new Dimension(1000, 600));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    private void initializeComponents() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(Color.WHITE);

        mainPanel.add(new LoginPanel(this), LOGIN);
        mainPanel.add(new DashboardPanel(), DASHBOARD);
        mainPanel.add(new DoctorPanel(), DOCTOR);
        mainPanel.add(new PatientPanel(), PATIENT);
        mainPanel.add(new AppointmentPanel(), APPOINTMENT);

        sidebar = createSidebar();
        JPanel topBar = createTopBar();

        add(topBar, BorderLayout.NORTH);
        add(sidebar, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);
    }

    public void showDashboard() {
        cardLayout.show(mainPanel, DASHBOARD);
        sidebar.setVisible(true);
    }

    private void showLogin() {
        sidebar.setVisible(false);
        cardLayout.show(mainPanel, LOGIN);
    }

    private JPanel createTopBar() {
        JPanel topBar = new GradientPanel(new Color(0x1A237E), new Color(0x3949AB));
        topBar.setPreferredSize(new Dimension(0, 60));
        topBar.setLayout(new BorderLayout());

        JLabel title = new JLabel("Healthcare Pro", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        clockLabel = new JLabel();
        clockLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        clockLabel.setForeground(Color.CYAN);
        clockLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        clockLabel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 30));

        topBar.add(title, BorderLayout.CENTER);
        topBar.add(clockLabel, BorderLayout.EAST);
        return topBar;
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(0x121212)); // dark mode background
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        String[][] menu = {
                {"Dashboard", DASHBOARD},
                {"Doctors", DOCTOR},
                {"Patients", PATIENT},
                {"Appointments", APPOINTMENT},
                {"Logout", LOGIN}
        };

        for (int i = 0; i < menu.length; i++) {
            String[] item = menu[i];
            JButton btn = createSidebarButton(item[0], item[1], i);
            gbc.gridy = i;
            sidebar.add(btn, gbc);
        }

        return sidebar;
    }

    private JButton createSidebarButton(String text, String card, int index) {
        // Assign each button a distinct gradient color
        Color[][] colors = {
                {new Color(0x1E88E5), new Color(0x42A5F5)}, // Dashboard - blue
                {new Color(0x43A047), new Color(0x66BB6A)}, // Doctors - green
                {new Color(0xFB8C00), new Color(0xFFB74D)}, // Patients - orange
                {new Color(0x8E24AA), new Color(0xBA68C8)}, // Appointments - purple
                {new Color(0xE53935), new Color(0xEF5350)}  // Logout - red
        };

        Color base1 = colors[index][0];
        Color base2 = colors[index][1];
        Color hover1 = base2.brighter();
        Color hover2 = base1.brighter();

        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, base1, getWidth(), getHeight(), base2));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                super.paintComponent(g);
                g2.dispose();
            }
        };

        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setHorizontalAlignment(SwingConstants.CENTER);
        btn.setBorder(BorderFactory.createEmptyBorder(14, 28, 14, 18));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setIconTextGap(12);

        // Hover effect
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setForeground(Color.YELLOW);
                btn.setBackground(hover1);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setForeground(Color.WHITE);
            }
        });

        btn.addActionListener(e -> {
            if (card.equals(LOGIN)) showLogin();
            else cardLayout.show(mainPanel, card);
            updateSidebarSelection(btn);
        });

        return btn;
    }

    private void updateSidebarSelection(JButton selected) {
        for (Component c : sidebar.getComponents()) {
            if (c instanceof JButton) c.setForeground(Color.WHITE);
        }
        selected.setForeground(Color.YELLOW);
    }

    private void startClock() {
        Timer timer = new Timer(1000, e -> {
            String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("EEE, MMM dd │ hh:mm:ss a"));
            clockLabel.setText(time);
        });
        timer.start();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) { e.printStackTrace(); }

        SwingUtilities.invokeLater(() -> {
            new MainDashboard().setVisible(true);
            DatabaseInitializer.initialize();
        });
    }
}
