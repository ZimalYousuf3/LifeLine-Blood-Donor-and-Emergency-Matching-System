package gui;

import algorithms.ExpressionConverter;
import model.DataStore;
import model.Request;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RequestPanel extends JPanel {
    DataStore store;
    static final int MAX = 300;
    Request[] all = new Request[MAX];

    JTextField patientField = new JTextField();
    JComboBox<String> bloodBox = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"});
    JComboBox<String> hospitalBox;
    JComboBox<String> urgencyBox = new JComboBox<>(new String[]{
            "1 - Accident / Emergency", "2 - Surgery", "3 - Planned surgery", "4 - Routine", "5 - Low"});

    JTextField calcField = new JTextField();
    JLabel calcResult = new JLabel(" ");

    JTextField searchField = new JTextField(10);
    DefaultTableModel model;
    JTable table;
    JLabel status = new JLabel("Ready");

    public RequestPanel(DataStore store) {
        this.store = store;
        setLayout(new BorderLayout(0, 14));
        setBackground(Theme.BG);
        setBorder(BorderFactory.createEmptyBorder(25, 30, 20, 30));

        String[] hospitalNames = store.hospitals.toText().split(", ");
        hospitalBox = new JComboBox<>(hospitalNames);

        Theme.styleField(patientField);
        Theme.styleField(calcField);
        Theme.styleField(searchField);
        Theme.styleCombo(bloodBox);
        Theme.styleCombo(hospitalBox);
        Theme.styleCombo(urgencyBox);

        // ----- card 1: new request -----
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setOpaque(false);
        form.add(Theme.label("Patient name"));
        form.add(patientField);
        form.add(Theme.label("Blood group"));
        form.add(bloodBox);
        form.add(Theme.label("Hospital"));
        form.add(hospitalBox);
        form.add(Theme.label("Urgency"));
        form.add(urgencyBox);

        JButton addBtn = makeButton("Add Request", Theme.GREEN);
        JButton serveBtn = makeButton("Serve Next", Theme.TEAL);
        JButton undoBtn = makeButton("Undo", Theme.GRAY);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(addBtn);
        buttons.add(serveBtn);
        buttons.add(undoBtn);

        addBtn.addActionListener(e -> addRequest());
        serveBtn.addActionListener(e -> serveNext());
        undoBtn.addActionListener(e -> undo());

        Card formCard = new Card(Color.WHITE);
        formCard.setLayout(new BorderLayout(0, 12));
        formCard.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        formCard.add(heading("New request", Theme.RED), BorderLayout.NORTH);
        formCard.add(form, BorderLayout.CENTER);
        formCard.add(buttons, BorderLayout.SOUTH);

        // ----- card 2: charges calculator -----
        JButton calcBtn = makeButton("Calculate", Theme.GREEN);
        calcBtn.addActionListener(e -> calculate());

        JPanel calcButtonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        calcButtonRow.setOpaque(false);
        calcButtonRow.add(calcBtn);

        JPanel calcTop = new JPanel(new GridLayout(3, 1, 0, 8));
        calcTop.setOpaque(false);
        calcTop.add(Theme.label("Type test charges, for example (500+200)*2"));
        calcTop.add(calcField);
        calcTop.add(calcButtonRow);

        calcResult.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        calcResult.setForeground(Theme.TEXT);
        calcResult.setVerticalAlignment(SwingConstants.TOP);

        JPanel calcBody = new JPanel(new BorderLayout(0, 12));
        calcBody.setOpaque(false);
        calcBody.add(calcTop, BorderLayout.NORTH);
        calcBody.add(calcResult, BorderLayout.CENTER);

        Card calcCard = new Card(Color.WHITE);
        calcCard.setLayout(new BorderLayout(0, 12));
        calcCard.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        calcCard.add(heading("Charges calculator", Theme.GREEN_DARK), BorderLayout.NORTH);
        calcCard.add(calcBody, BorderLayout.CENTER);

        JPanel cardsRow = new JPanel(new GridLayout(1, 2, 18, 0));
        cardsRow.setOpaque(false);
        cardsRow.add(formCard);
        cardsRow.add(calcCard);

        JLabel title = new JLabel("Requests");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.TEXT);

        JPanel top = new JPanel(new BorderLayout(0, 12));
        top.setOpaque(false);
        top.add(title, BorderLayout.NORTH);
        top.add(cardsRow, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        // ----- table card -----
        JButton searchBtn = makeButton("Search ID", Theme.GREEN);
        JButton showAllBtn = makeButton("Show All", Theme.GRAY);
        JButton cancelBtn = makeButton("Cancel Request", Theme.RED);

        searchBtn.addActionListener(e -> search());
        showAllBtn.addActionListener(e -> showAll());
        cancelBtn.addActionListener(e -> cancelRequest());

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        toolbar.setOpaque(false);
        toolbar.add(Theme.label("Request ID"));
        toolbar.add(searchField);
        toolbar.add(searchBtn);
        toolbar.add(showAllBtn);
        toolbar.add(cancelBtn);

        String[] cols = {"ID", "Patient", "Blood Group", "Hospital", "Urgency", "Status"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        table.setDefaultEditor(Object.class, null);
        Theme.styleTable(table);

        Card tableCard = new Card(Color.WHITE);
        tableCard.setLayout(new BorderLayout(0, 10));
        tableCard.setBorder(BorderFactory.createEmptyBorder(14, 14, 12, 14));
        tableCard.add(toolbar, BorderLayout.NORTH);
        tableCard.add(Theme.scroll(table), BorderLayout.CENTER);
        add(tableCard, BorderLayout.CENTER);

        status.setFont(Theme.NORMAL);
        status.setForeground(Theme.GREEN_DARK);
        add(status, BorderLayout.SOUTH);

        showAll();
    }

    // ---------- small helpers ----------
    JButton makeButton(String text, Color color) {
        JButton b = new JButton(text);
        Theme.styleButton(b, color);
        return b;
    }

    JLabel heading(String text, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 16));
        l.setForeground(color);
        return l;
    }

    String statusText(Request r) {
        if (r.served) {
            return "Served";
        }
        if (r.urgency <= 2) {
            return "Waiting (critical)";
        }
        return "Waiting (normal)";
    }

    int loadAll() {
        return store.requests.toArray(all);
    }

    void showTable(Request[] list, int n) {
        model.setRowCount(0);
        for (int i = 0; i < n; i++) {
            Request r = list[i];
            model.addRow(new Object[]{r.id, r.patient, r.bloodGroup, r.hospital, r.urgency, statusText(r)});
        }
    }

    void showAll() {
        int n = loadAll();
        showTable(all, n);
    }

    int selectedId() {
        int row = table.getSelectedRow();
        if (row == -1) {
            status.setText("Please click a request row in the table first");
            return -1;
        }
        return Integer.parseInt(model.getValueAt(row, 0).toString());
    }

    // ---------- button actions ----------
    void addRequest() {
        String patient = patientField.getText().trim();
        if (patient.equals("")) {
            status.setText("Please enter the patient name");
            return;
        }

        int n = loadAll();
        if (n >= MAX) {
            status.setText("Request list is full");
            return;
        }

        int id;
        if (n == 0) {
            id = 101;
        } else {
            id = all[n - 1].id + 1;
        }

        int urgency = urgencyBox.getSelectedIndex() + 1;
        String blood = (String) bloodBox.getSelectedItem();
        String hospital = (String) hospitalBox.getSelectedItem();

        Request r = new Request(id, patient, blood, hospital, urgency);
        if (store.addRequest(r)) {
            patientField.setText("");
            showAll();
            if (urgency <= 2) {
                status.setText("Request " + id + " added: critical, sent to the heap");
            } else {
                status.setText("Request " + id + " added: normal, waiting in the queue");
            }
        } else {
            status.setText("Could not add the request");
        }
    }

    void serveNext() {
        Request r = store.serveNext();
        if (r == null) {
            status.setText("No requests are waiting");
            return;
        }
        showAll();
        status.setText("Serving request " + r.id + " (" + r.patient + ")");
        JOptionPane.showMessageDialog(this, "Now serving\n\nPatient: " + r.patient
                + "\nBlood group: " + r.bloodGroup
                + "\nHospital: " + r.hospital
                + "\nUrgency: " + r.urgency
                + "\n\nOpen the Map page to find donors and the route.");
    }

    void cancelRequest() {
        int id = selectedId();
        if (id == -1) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this, "Cancel request " + id + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        store.cancelRequest(id);
        status.setText("Request " + id + " cancelled");
        showAll();
    }

    void undo() {
        status.setText(store.undoLast());
        showAll();
    }

    void search() {
        try {
            int id = Integer.parseInt(searchField.getText().trim());
            Request r = store.requests.search(id);
            Request[] one = new Request[1];
            if (r == null) {
                showTable(one, 0);
                status.setText("Request " + id + " not found");
            } else {
                one[0] = r;
                showTable(one, 1);
                status.setText("Request " + id + " found");
            }
        } catch (NumberFormatException e) {
            status.setText("Request ID must be a number");
        }
    }

    void calculate() {
        String expr = calcField.getText().trim();
        if (expr.equals("")) {
            calcResult.setText("Please type the charges first");
            return;
        }
        try {
            String postfix = ExpressionConverter.infixToPostfix(expr);
            String prefix = ExpressionConverter.infixToPrefix(expr);
            int answer = ExpressionConverter.evaluatePostfix(postfix);
            calcResult.setText("<html>Postfix: " + postfix + "<br>Prefix: " + prefix
                    + "<br><br><b>Total: Rs. " + answer + "</b></html>");
        } catch (Exception e) {
            calcResult.setText("Invalid expression. Use numbers and + - * / ( )");
        }
    }
}