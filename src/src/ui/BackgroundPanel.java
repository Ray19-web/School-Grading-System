package src.ui;

import java.awt.*;
import javax.swing.*;

public class BackgroundPanel extends JPanel {

    private Color startColor = Color.BLUE;
    private Color endColor = Color.CYAN;

    public BackgroundPanel() {
        setOpaque(false); // important for custom painting
    }

    public BackgroundPanel(Color start, Color end) {
        this();
        this.startColor = start;
        this.endColor = end;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        int w = getWidth();
        int h = getHeight();
        GradientPaint gp = new GradientPaint(0, 0, startColor, w, h, endColor);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, w, h);
    }
}
