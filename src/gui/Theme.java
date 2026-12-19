package gui;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class Theme {
    public static final Color GREEN_DARK = new Color(10, 84, 66);
    public static final Color GREEN = new Color(20, 150, 110);
    public static final Color GREEN_LIGHT = new Color(214, 240, 230);
    public static final Color RED = new Color(206, 32, 62);
    public static final Color TEAL = new Color(0, 147, 168);
    public static final Color AMBER = new Color(234, 150, 20);
    public static final Color GRAY = new Color(96, 110, 118);
    public static final Color BG = new Color(241, 246, 244);
    public static final Color TEXT = new Color(38, 50, 56);

    public static final Font TITLE = new Font("Segoe UI", Font.BOLD, 26);
    public static final Font BOLD = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font NORMAL = new Font("Segoe UI", Font.PLAIN, 13);

    public static JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(BOLD);
        l.setForeground(TEXT);
        return l;
    }

    public static void styleButton(JButton b, Color color) {
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFont(BOLD);
        b.setOpaque(true);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(9, 16, 9, 16));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void styleField(JTextField f) {
        f.setFont(NORMAL);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(198, 210, 205)),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
    }

    public static void styleCombo(JComboBox<String> c) {
        c.setFont(NORMAL);
        c.setBackground(Color.WHITE);
    }

    public static void styleTable(JTable t) {
        t.setRowHeight(30);
        t.setFont(NORMAL);
        t.setForeground(TEXT);
        t.setGridColor(new Color(228, 236, 233));
        t.setShowVerticalLines(false);
        t.setSelectionBackground(GREEN_LIGHT);
        t.setSelectionForeground(TEXT);

        JTableHeader h = t.getTableHeader();
        h.setBackground(GREEN_DARK);
        h.setForeground(Color.WHITE);
        h.setFont(BOLD);
        h.setPreferredSize(new Dimension(100, 36));
    }

    public static JScrollPane scroll(JTable t) {
        JScrollPane sp = new JScrollPane(t);
        sp.setBorder(BorderFactory.createEmptyBorder());
        sp.getViewport().setBackground(Color.WHITE);
        return sp;
    }
}