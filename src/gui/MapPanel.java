package gui;

import algorithms.Sorting;
import model.DataStore;
import model.Donor;
import model.Request;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MapPanel extends JPanel {
    DataStore store;
    static final int MAX = 200;
    Donor[] all = new Donor[MAX];
    Donor[] found = new Donor[MAX];
    int foundCount = 0;
    Request shown;

    JComboBox<String> hospitalBox;
    JComboBox<String> bloodBox = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"});
    MapCanvas canvas;
    DefaultTableModel model;
    JTable table;
    JTextArea routeText = new JTextArea(4, 20);
    JLabel status = new JLabel("Choose a hospital and a blood group, then click Find Donors");

    public MapPanel(DataStore store) {
        this.store = store;
        setLayout(new BorderLayout(0, 14));
        setBackground(Theme.BG);
        setBorder(BorderFactory.createEmptyBorder(25, 30, 20, 30));

        String[] hospitalNames = new String[store.hospitalList.length];
        for (int i = 0; i < hospitalNames.length; i++) {
            hospitalNames[i] = store.hospitalList[i].name;
        }
        hospitalBox = new JComboBox<>(hospitalNames);
        Theme.styleCombo(hospitalBox);
        Theme.styleCombo(bloodBox);

        // ----- controls card -----
        JButton servedBtn = makeButton("Use Served Request", Theme.TEAL);
        JButton findBtn = makeButton("Find Donors", Theme.GREEN);
        JButton areasBtn = makeButton("Connected Areas", Theme.AMBER);
        servedBtn.addActionListener(e -> useServed());
        findBtn.addActionListener(e -> findDonors());
        areasBtn.addActionListener(e -> showAreas());

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        row1.setOpaque(false);
        row1.add(Theme.label("Hospital"));
        row1.add(hospitalBox);
        row1.add(Theme.label("Blood group"));
        row1.add(bloodBox);

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        row2.setOpaque(false);
        row2.add(servedBtn);
        row2.add(findBtn);
        row2.add(areasBtn);

        JPanel controls = new JPanel(new GridLayout(2, 1, 0, 10));
        controls.setOpaque(false);
        controls.add(row1);
        controls.add(row2);

        Card controlsCard = new Card(Color.WHITE);
        controlsCard.setLayout(new BorderLayout());
        controlsCard.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        controlsCard.add(controls, BorderLayout.CENTER);

        JLabel title = new JLabel("Map and Route Finder");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.TEXT);

        JPanel top = new JPanel(new BorderLayout(0, 12));
        top.setOpaque(false);
        top.add(title, BorderLayout.NORTH);
        top.add(controlsCard, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        // ----- map card -----
        boolean[] isHospital = new boolean[store.city.getV()];
        for (int i = 0; i < store.hospitalList.length; i++) {
            isHospital[store.hospitalList[i].mapPoint] = true;
        }
        canvas = new MapCanvas(store.city, isHospital);

        Card mapCard = new Card(Color.WHITE);
        mapCard.setLayout(new BorderLayout());
        mapCard.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        mapCard.add(canvas, BorderLayout.CENTER);

        // ----- results card -----
        model = new DefaultTableModel(new String[]{"Name", "Area", "Phone", "Distance"}, 0);
        table = new JTable(model);
        table.setDefaultEditor(Object.class, null);
        Theme.styleTable(table);
        table.getSelectionModel().addListSelectionListener(e -> showRoute());

        JLabel resultTitle = new JLabel("Matching donors (nearest first)");
        resultTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        resultTitle.setForeground(Theme.RED);

        routeText.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        routeText.setForeground(Theme.TEXT);
        routeText.setLineWrap(true);
        routeText.setWrapStyleWord(true);
        routeText.setEditable(false);
        routeText.setOpaque(false);

        Card resultCard = new Card(Color.WHITE);
        resultCard.setLayout(new BorderLayout(0, 10));
        resultCard.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        resultCard.setPreferredSize(new Dimension(400, 100));
        resultCard.add(resultTitle, BorderLayout.NORTH);
        resultCard.add(Theme.scroll(table), BorderLayout.CENTER);
        resultCard.add(routeText, BorderLayout.SOUTH);

        JPanel center = new JPanel(new BorderLayout(18, 0));
        center.setOpaque(false);
        center.add(mapCard, BorderLayout.CENTER);
        center.add(resultCard, BorderLayout.EAST);
        add(center, BorderLayout.CENTER);

        status.setFont(Theme.NORMAL);
        status.setForeground(Theme.GREEN_DARK);
        add(status, BorderLayout.SOUTH);
    }

    // ---------- small helpers ----------
    JButton makeButton(String text, Color color) {
        JButton b = new JButton(text);
        Theme.styleButton(b, color);
        return b;
    }

    int hospitalPoint() {
        return store.hospitalList[hospitalBox.getSelectedIndex()].mapPoint;
    }

    int pointOf(String area) {
        for (int i = 0; i < store.city.getV(); i++) {
            if (store.city.getName(i).equals(area)) {
                return i;
            }
        }
        return -1;
    }

    String namesText(int[] points) {
        String text = "";
        for (int i = 0; i < points.length; i++) {
            text = text + store.city.getName(points[i]);
            if (i < points.length - 1) {
                text = text + ", ";
            }
        }
        return text;
    }

    void fillTable() {
        model.setRowCount(0);
        for (int i = 0; i < foundCount; i++) {
            Donor d = found[i];
            model.addRow(new Object[]{d.name, d.area, d.phone, d.distance + " km"});
        }
    }

    // ---------- called when the page is opened ----------
    public void refresh() {
        if (store.lastServed != null && store.lastServed != shown) {
            shown = store.lastServed;
            useServed();
            findDonors();
        }
    }

    // ---------- button actions ----------
    void useServed() {
        Request r = store.lastServed;
        if (r == null) {
            status.setText("No request has been served yet");
            return;
        }
        bloodBox.setSelectedItem(r.bloodGroup);
        for (int i = 0; i < store.hospitalList.length; i++) {
            if (store.hospitalList[i].name.equals(r.hospital)) {
                hospitalBox.setSelectedIndex(i);
            }
        }
        status.setText("Filled from request " + r.id + " (" + r.patient + ")");
    }

    void findDonors() {
        String blood = (String) bloodBox.getSelectedItem();
        int hosp = hospitalPoint();
        int[] order = store.city.bfsOrder(hosp);
        int n = store.donors.toArray(all);

        foundCount = 0;
        for (int i = 0; i < order.length; i++) {
            String area = store.city.getName(order[i]);
            store.city.dijkstra(order[i], hosp);
            int km = store.city.routeKm;

            for (int j = 0; j < n; j++) {
                if (all[j].bloodGroup.equals(blood) && all[j].area.equals(area)) {
                    all[j].distance = km;
                    found[foundCount] = all[j];
                    foundCount++;
                }
            }
        }

        Sorting.quickSortByDistance(found, 0, foundCount - 1);
        fillTable();

        if (foundCount == 0) {
            canvas.setRoute(new int[0]);
            routeText.setText("No donor with blood group " + blood + " can reach this hospital.");
            status.setText("0 matching donors found");
        } else {
            table.setRowSelectionInterval(0, 0);
            status.setText(foundCount + " matching donor(s) found. Areas searched (BFS order): " + namesText(order));
        }
    }

    void showRoute() {
        int row = table.getSelectedRow();
        if (row == -1 || row >= foundCount) {
            return;
        }
        Donor d = found[row];
        String text = store.city.dijkstra(pointOf(d.area), hospitalPoint());
        canvas.setRoute(store.city.routePoints);
        routeText.setText("Shortest route for " + d.name + "\n" + text);
    }

    void showAreas() {
        int[] order = store.city.dfsOrder(hospitalPoint());
        canvas.setRoute(new int[0]);
        routeText.setText("Connected areas (DFS)\n" + namesText(order));
        status.setText(order.length + " points are connected to " + hospitalBox.getSelectedItem());
    }
}