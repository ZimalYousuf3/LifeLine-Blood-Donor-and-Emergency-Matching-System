package gui;

import algorithms.Searching;
import algorithms.Sorting;
import model.DataStore;
import model.Donor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DonorPanel extends JPanel {
    DataStore store;
    static final int MAX = 200;
    Donor[] all = new Donor[MAX];

    JTextField idField = new JTextField();
    JTextField nameField = new JTextField();
    JTextField phoneField = new JTextField();
    JTextField distField = new JTextField();
    JComboBox<String> bloodBox = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"});
    JComboBox<String> areaBox = new JComboBox<>(new String[]{"Saddar", "Chaklala", "Satellite Town", "Committee Chowk"});

    JComboBox<String> searchBy = new JComboBox<>(new String[]{"ID", "Name", "Phone", "Blood Group"});
    JTextField searchField = new JTextField(14);

    DefaultTableModel model;
    JTable table;
    JLabel status = new JLabel("Ready");

    public DonorPanel(DataStore store) {
        this.store = store;
        setLayout(new BorderLayout(0, 14));
        setBackground(Theme.BG);
        setBorder(BorderFactory.createEmptyBorder(25, 30, 20, 30));

        // ----- style the inputs -----
        Theme.styleField(idField);
        Theme.styleField(nameField);
        Theme.styleField(phoneField);
        Theme.styleField(distField);
        Theme.styleField(searchField);
        Theme.styleCombo(bloodBox);
        Theme.styleCombo(areaBox);
        Theme.styleCombo(searchBy);

        // ----- card 1: form and action buttons -----
        JPanel form = new JPanel(new GridLayout(3, 4, 12, 10));
        form.setOpaque(false);
        form.add(Theme.label("ID"));
        form.add(idField);
        form.add(Theme.label("Name"));
        form.add(nameField);
        form.add(Theme.label("Phone"));
        form.add(phoneField);
        form.add(Theme.label("Distance (km)"));
        form.add(distField);
        form.add(Theme.label("Blood group"));
        form.add(bloodBox);
        form.add(Theme.label("Area"));
        form.add(areaBox);

        JButton addBtn = makeButton("Add Donor", Theme.GREEN);
        JButton delBtn = makeButton("Delete Donor", Theme.RED);
        JButton donateBtn = makeButton("Record Donation", Theme.TEAL);
        JButton historyBtn = makeButton("View History", Theme.AMBER);
        JButton undoBtn = makeButton("Undo", Theme.GRAY);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(addBtn);
        buttons.add(delBtn);
        buttons.add(donateBtn);
        buttons.add(historyBtn);
        buttons.add(undoBtn);

        addBtn.addActionListener(e -> addDonor());
        delBtn.addActionListener(e -> deleteDonor());
        donateBtn.addActionListener(e -> recordDonation());
        historyBtn.addActionListener(e -> viewHistory());
        undoBtn.addActionListener(e -> undo());

        Card formCard = new Card(Color.WHITE);
        formCard.setLayout(new BorderLayout(0, 14));
        formCard.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        formCard.add(form, BorderLayout.CENTER);
        formCard.add(buttons, BorderLayout.SOUTH);

        // ----- card 2: search and sort -----
        JButton searchBtn = makeButton("Search", Theme.GREEN);
        JButton showAllBtn = makeButton("Show All", Theme.GRAY);
        JButton sortId = makeButton("Sort by ID", Theme.TEAL);
        JButton sortName = makeButton("Sort by Name", Theme.TEAL);
        JButton sortDist = makeButton("Sort by Distance", Theme.TEAL);

        JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        searchRow.setOpaque(false);
        searchRow.add(Theme.label("Search by"));
        searchRow.add(searchBy);
        searchRow.add(searchField);
        searchRow.add(searchBtn);
        searchRow.add(showAllBtn);

        JPanel sortRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        sortRow.setOpaque(false);
        sortRow.add(Theme.label("Sort"));
        sortRow.add(sortId);
        sortRow.add(sortName);
        sortRow.add(sortDist);

        searchBtn.addActionListener(e -> search());
        showAllBtn.addActionListener(e -> showAll());
        sortId.addActionListener(e -> sortBy("id"));
        sortName.addActionListener(e -> sortBy("name"));
        sortDist.addActionListener(e -> sortBy("distance"));

        JPanel tools = new JPanel(new GridLayout(2, 1, 0, 10));
        tools.setOpaque(false);
        tools.add(searchRow);
        tools.add(sortRow);

        Card toolsCard = new Card(Color.WHITE);
        toolsCard.setLayout(new BorderLayout());
        toolsCard.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        toolsCard.add(tools, BorderLayout.CENTER);

        // ----- top part: title and the two cards -----
        JLabel title = new JLabel("Donors");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.TEXT);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        formCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        toolsCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.add(title);
        top.add(Box.createVerticalStrut(12));
        top.add(formCard);
        top.add(Box.createVerticalStrut(12));
        top.add(toolsCard);
        add(top, BorderLayout.NORTH);

        // ----- table card -----
        String[] cols = {"ID", "Name", "Phone", "Blood Group", "Area", "Distance (km)"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        table.setDefaultEditor(Object.class, null);
        Theme.styleTable(table);

        Card tableCard = new Card(Color.WHITE);
        tableCard.setLayout(new BorderLayout());
        tableCard.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        tableCard.add(Theme.scroll(table), BorderLayout.CENTER);
        add(tableCard, BorderLayout.CENTER);

        status.setFont(Theme.NORMAL);
        status.setForeground(Theme.GREEN_DARK);
        add(status, BorderLayout.SOUTH);

        showAll();
    }

    JButton makeButton(String text, Color color) {
        JButton b = new JButton(text);
        Theme.styleButton(b, color);
        return b;
    }

    // ---------- helpers ----------
    int loadAll() {
        return store.donors.toArray(all);
    }

    void showTable(Donor[] list, int n) {
        model.setRowCount(0);
        for (int i = 0; i < n; i++) {
            Donor d = list[i];
            model.addRow(new Object[]{d.id, d.name, d.phone, d.bloodGroup, d.area, d.distance});
        }
    }

    void showAll() {
        int n = loadAll();
        showTable(all, n);
    }

    int selectedId() {
        int row = table.getSelectedRow();
        if (row == -1) {
            status.setText("Please click a donor row in the table first");
            return -1;
        }
        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }

    void clearFields() {
        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        distField.setText("");
    }

    // ---------- button actions ----------
    void addDonor() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            int dist = Integer.parseInt(distField.getText().trim());
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String blood = (String) bloodBox.getSelectedItem();
            String area = (String) areaBox.getSelectedItem();

            if (id <= 0) {
                status.setText("ID must be a positive number");
                return;
            }
            if (name.equals("")) {
                status.setText("Please enter a name");
                return;
            }
            if (!phone.matches("[0-9]{10,15}")) {
                status.setText("Phone must be 10 to 15 digits, numbers only");
                return;
            }
            if (loadAll() >= MAX) {
                status.setText("Donor list is full");
                return;
            }

            Donor d = new Donor(id, name, phone, blood, area, dist);
            if (store.addDonor(d)) {
                status.setText("Donor added");
                clearFields();
                showAll();
            } else {
                status.setText("This ID or phone number already exists");
            }
        } catch (NumberFormatException e) {
            status.setText("ID and distance must be numbers");
        }
    }

    void deleteDonor() {
        int id = selectedId();
        if (id == -1) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this, "Delete donor " + id + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        store.deleteDonor(id);
        status.setText("Donor " + id + " deleted");
        showAll();
    }

    void recordDonation() {
        int id = selectedId();
        if (id == -1) {
            return;
        }
        String date = JOptionPane.showInputDialog(this, "Donation date (dd-mm-yyyy):");
        if (date == null || date.trim().equals("")) {
            return;
        }
        store.recordDonation(id, date.trim());
        status.setText("Donation recorded for donor " + id);
    }

    void viewHistory() {
        int id = selectedId();
        if (id == -1) {
            return;
        }
        Donor d = store.donors.search(id);
        String text = d.history.toText();
        if (text.equals("")) {
            text = "No donations yet";
        }
        JOptionPane.showMessageDialog(this, d.name + ": " + text);
    }

    void undo() {
        status.setText(store.undoLast());
        showAll();
    }

    void search() {
        String by = (String) searchBy.getSelectedItem();
        String text = searchField.getText().trim();
        if (text.equals("")) {
            status.setText("Type something to search");
            return;
        }

        int n = loadAll();
        Donor[] found = new Donor[MAX];
        int count = 0;

        try {
            if (by.equals("ID")) {
                int pos = Searching.binarySearchById(all, n, Integer.parseInt(text));
                if (pos != -1) {
                    found[count] = all[pos];
                    count++;
                }
            } else if (by.equals("Name")) {
                int pos = Searching.linearSearchByName(all, n, text);
                if (pos != -1) {
                    found[count] = all[pos];
                    count++;
                }
            } else if (by.equals("Phone")) {
                Donor d = store.phones.search(text);
                if (d != null) {
                    found[count] = d;
                    count++;
                }
            } else {
                for (int i = 0; i < n; i++) {
                    if (all[i].bloodGroup.equalsIgnoreCase(text)) {
                        found[count] = all[i];
                        count++;
                    }
                }
            }
        } catch (NumberFormatException e) {
            status.setText("ID and phone must be numbers only");
            return;
        }

        showTable(found, count);
        status.setText(count + " donor(s) found");
    }

    void sortBy(String how) {
        int n = loadAll();
        if (how.equals("id")) {
            Sorting.bubbleSortById(all, n);
        } else if (how.equals("name")) {
            Sorting.mergeSortByName(all, 0, n - 1);
        } else {
            Sorting.quickSortByDistance(all, 0, n - 1);
        }
        showTable(all, n);
        status.setText("Sorted by " + how);
    }
}