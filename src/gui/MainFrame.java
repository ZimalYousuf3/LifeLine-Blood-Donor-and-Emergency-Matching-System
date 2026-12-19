package gui;

import model.DataStore;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    CardLayout cards = new CardLayout();
    JPanel pages = new JPanel(cards);
    DashboardPanel dashboard;
    DonorPanel donorPanel;
    RequestPanel requestPanel;
    MapPanel mapPanel;
    JButton[] navButtons;

    public MainFrame(DataStore store) {
        setTitle("LifeLine: Blood Donor and Emergency Matching System");
        setSize(1200, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        dashboard = new DashboardPanel(store);
        donorPanel = new DonorPanel(store);
        requestPanel = new RequestPanel(store);
        pages.add(dashboard, "Dashboard");
        pages.add(donorPanel, "Donors");
        pages.add(requestPanel, "Requests");
        mapPanel = new MapPanel(store);
        pages.add(mapPanel, "Map");

        add(buildSidebar(), BorderLayout.WEST);
        add(pages, BorderLayout.CENTER);

        open("Dashboard");
    }

    JPanel buildSidebar() {
        JPanel side = new JPanel();
        side.setBackground(Theme.GREEN_DARK);
        side.setPreferredSize(new Dimension(220, 0));
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("<html><span style='color:white'>Life</span><span style='color:#FF6B81'>Line</span></html>");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 30));
        logo.setBorder(BorderFactory.createEmptyBorder(28, 25, 2, 10));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel tagline = new JLabel("Blood Donor Matching");
        tagline.setFont(Theme.NORMAL);
        tagline.setForeground(new Color(190, 225, 212));
        tagline.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 10));
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);

        side.add(logo);
        side.add(tagline);
        side.add(Box.createVerticalStrut(35));

        String[] names = {"Dashboard", "Donors", "Requests", "Map"};
        navButtons = new JButton[names.length];

        for (int i = 0; i < names.length; i++) {
            String page = names[i];
            JButton b = new JButton(page);
            b.setFont(new Font("Segoe UI", Font.BOLD, 15));
            b.setForeground(Color.WHITE);
            b.setBackground(Theme.GREEN_DARK);
            b.setOpaque(true);
            b.setFocusPainted(false);
            b.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 10));
            b.setHorizontalAlignment(SwingConstants.LEFT);
            b.setMaximumSize(new Dimension(220, 48));
            b.setPreferredSize(new Dimension(220, 46));
            b.setAlignmentX(Component.LEFT_ALIGNMENT);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            b.addActionListener(e -> open(page));
            navButtons[i] = b;
            side.add(b);
        }

        side.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("CS216 DSA Project");
        footer.setFont(Theme.NORMAL);
        footer.setForeground(new Color(190, 225, 212));
        footer.setBorder(BorderFactory.createEmptyBorder(0, 25, 20, 10));
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);
        side.add(footer);

        return side;
    }

    JPanel placeholder(String text) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Theme.BG);
        JLabel l = new JLabel(text);
        l.setFont(Theme.TITLE);
        l.setForeground(Theme.GRAY);
        p.add(l);
        return p;
    }

    void open(String page) {
        if (page.equals("Dashboard")) {
            dashboard.refresh();
        } else if (page.equals("Donors")) {
            donorPanel.showAll();
        } else if (page.equals("Requests")) {
            requestPanel.showAll();
        } else if (page.equals("Map")) {
            mapPanel.refresh();
        }
        cards.show(pages, page);

        for (int i = 0; i < navButtons.length; i++) {
            if (navButtons[i].getText().equals(page)) {
                navButtons[i].setBackground(Theme.GREEN);
            } else {
                navButtons[i].setBackground(Theme.GREEN_DARK);
            }
        }
    }
}