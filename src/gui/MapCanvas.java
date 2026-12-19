package gui;

import structures.Graph;

import javax.swing.*;
import java.awt.*;

public class MapCanvas extends JPanel {
    Graph city;
    boolean[] isHospital;
    double[] fx = {0.12, 0.36, 0.36, 0.58, 0.78, 0.78};
    double[] fy = {0.50, 0.14, 0.76, 0.48, 0.14, 0.76};
    int[] route = new int[0];

    public MapCanvas(Graph city, boolean[] isHospital) {
        this.city = city;
        this.isHospital = isHospital;
        setOpaque(false);
    }

    public void setRoute(int[] route) {
        this.route = route;
        repaint();
    }

    int px(int i) {
        return (int) (fx[i] * getWidth());
    }

    int py(int i) {
        return (int) (fy[i] * getHeight());
    }

    boolean onRoute(int a, int b) {
        for (int i = 0; i < route.length - 1; i++) {
            if ((route[i] == a && route[i + 1] == b) || (route[i] == b && route[i + 1] == a)) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setFont(Theme.BOLD);
        FontMetrics fm = g2.getFontMetrics();
        int n = city.getV();

        // roads and their km labels
        for (int a = 0; a < n; a++) {
            for (int b = a + 1; b < n; b++) {
                int km = city.getWeight(a, b);
                if (km == -1) {
                    continue;
                }
                boolean hot = onRoute(a, b);
                if (hot) {
                    g2.setColor(Theme.RED);
                    g2.setStroke(new BasicStroke(6));
                } else {
                    g2.setColor(new Color(190, 205, 200));
                    g2.setStroke(new BasicStroke(3));
                }
                g2.drawLine(px(a), py(a), px(b), py(b));

                String label = km + " km";
                int w = fm.stringWidth(label);
                int mx = (px(a) + px(b)) / 2;
                int my = (py(a) + py(b)) / 2;
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(mx - w / 2 - 6, my - 11, w + 12, 22, 10, 10);
                if (hot) {
                    g2.setColor(Theme.RED);
                } else {
                    g2.setColor(Theme.GRAY);
                }
                g2.drawString(label, mx - w / 2, my + 5);
            }
        }

        // points
        g2.setStroke(new BasicStroke(4));
        for (int i = 0; i < n; i++) {
            if (route.length > 0 && route[0] == i) {
                g2.setColor(Theme.AMBER);
                g2.drawOval(px(i) - 21, py(i) - 21, 42, 42);
            }

            if (isHospital[i]) {
                g2.setColor(Theme.RED);
            } else {
                g2.setColor(Theme.GREEN);
            }
            g2.fillOval(px(i) - 16, py(i) - 16, 32, 32);

            if (isHospital[i]) {
                g2.setColor(Color.WHITE);
                g2.drawString("H", px(i) - fm.stringWidth("H") / 2, py(i) + 5);
            }

            String name = city.getName(i);
            g2.setColor(Theme.TEXT);
            g2.drawString(name, px(i) - fm.stringWidth(name) / 2, py(i) + 36);
        }
    }
}