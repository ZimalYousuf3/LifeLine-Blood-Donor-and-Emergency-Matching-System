package gui;

import model.DataStore;
import model.Donor;
import model.Request;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardPanel extends JPanel {
    DataStore store;
    JLabel donorsNum = new JLabel("0");
    JLabel criticalNum = new JLabel("0");
    JLabel normalNum = new JLabel("0");
    JLabel hospitalsNum = new JLabel("0");
    JLabel nextLabel = new JLabel();
    DefaultTableModel bloodModel;

    public DashboardPanel(DataStore store) {
        this.store = store;
        setLayout(new BorderLayout(0, 18));
        setBackground(Theme.BG);
        setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("Dashboard");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.TEXT);
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 18));
        center.setOpaque(false);

        JPanel stats = new JPanel(new GridLayout(1, 4, 18, 0));
        stats.setOpaque(false);
        stats.setPreferredSize(new Dimension(100, 125));
        stats.add(statCard("Total Donors", donorsNum, "registered", Theme.GREEN));
        stats.add(statCard("Critical Requests", criticalNum, "waiting in the heap", Theme.RED));
        stats.add(statCard("Normal Requests", normalNum, "waiting in the queue", Theme.TEAL));
        stats.add(statCard("Hospitals", hospitalsNum, "on the city map", Theme.AMBER));
        center.add(stats, BorderLayout.NORTH);

        JPanel bottom = new JPanel(new GridLayout(1, 2, 18, 0));
        bottom.setOpaque(false);
        bottom.add(bloodCard());
        bottom.add(nextCard());
        center.add(bottom, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);
        refresh();
    }

    Card statCard(String title, JLabel number, String note, Color color) {
        Card c = new Card(color);
        c.setLayout(new BorderLayout());
        c.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));

        JLabel t = new JLabel(title);
        t.setFont(Theme.BOLD);
        t.setForeground(Color.WHITE);

        number.setFont(new Font("Segoe UI", Font.BOLD, 40));
        number.setForeground(Color.WHITE);

        JLabel n = new JLabel(note);
        n.setFont(Theme.NORMAL);
        n.setForeground(new Color(255, 255, 255, 210));

        c.add(t, BorderLayout.NORTH);
        c.add(number, BorderLayout.CENTER);
        c.add(n, BorderLayout.SOUTH);
        return c;
    }

    Card bloodCard() {
        Card c = new Card(Color.WHITE);
        c.setLayout(new BorderLayout(0, 10));
        c.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));

        JLabel t = new JLabel("Donors by blood group");
        t.setFont(new Font("Segoe UI", Font.BOLD, 16));
        t.setForeground(Theme.TEXT);

        bloodModel = new DefaultTableModel(new String[]{"Blood Group", "Donors"}, 0);
        JTable table = new JTable(bloodModel);
        table.setDefaultEditor(Object.class, null);
        Theme.styleTable(table);

        c.add(t, BorderLayout.NORTH);
        c.add(Theme.scroll(table), BorderLayout.CENTER);
        return c;
    }

    Card nextCard() {
        Card c = new Card(Color.WHITE);
        c.setLayout(new BorderLayout(0, 10));
        c.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));

        JLabel t = new JLabel("Next critical request");
        t.setFont(new Font("Segoe UI", Font.BOLD, 16));
        t.setForeground(Theme.RED);

        nextLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        nextLabel.setForeground(Theme.TEXT);
        nextLabel.setVerticalAlignment(SwingConstants.TOP);

        c.add(t, BorderLayout.NORTH);
        c.add(nextLabel, BorderLayout.CENTER);
        return c;
    }

    public void refresh() {
        Donor[] list = new Donor[200];
        int n = store.donors.toArray(list);

        donorsNum.setText("" + n);
        criticalNum.setText("" + store.critical.getSize());
        normalNum.setText("" + store.normal.getCount());
        hospitalsNum.setText("" + store.hospitalList.length);

        String[] groups = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        bloodModel.setRowCount(0);
        for (int g = 0; g < groups.length; g++) {
            int count = 0;
            for (int i = 0; i < n; i++) {
                if (list[i].bloodGroup.equals(groups[g])) {
                    count++;
                }
            }
            bloodModel.addRow(new Object[]{groups[g], count});
        }

        if (store.critical.isEmpty()) {
            nextLabel.setText("<html>No critical request is waiting.</html>");
        } else {
            Request r = store.critical.peek();
            nextLabel.setText("<html><b>" + r.patient + "</b><br>Blood group: " + r.bloodGroup
                    + "<br>Hospital: " + r.hospital + "<br>Urgency: " + r.urgency + "</html>");
        }
    }
}