package ui.components;

import javax.swing.*;
import java.awt.*;

public class GradientPanel extends JPanel {
    private Color[] colors;

    public GradientPanel(Color... colors) {
        this.colors = colors;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (colors.length >= 2) {
            GradientPaint gp = new GradientPaint(0, 0, colors[0], getWidth(), getHeight(), colors[colors.length - 1]);
            g2.setPaint(gp);
        }
        g2.fillRect(0, 0, getWidth(), getHeight());
    }
}