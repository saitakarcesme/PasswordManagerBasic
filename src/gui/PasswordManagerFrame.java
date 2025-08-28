package gui;

import model.PasswordEntry;
import util.FileUtils;
import util.PasswordGenerator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class PasswordManagerFrame extends JFrame {

    private List<PasswordEntry> entries = new ArrayList<>();
    private Set<String> categories = new HashSet<>();
    private File file;
    private String masterPassword;

    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField nameField, websiteField, categoryField, passwordField, locationField, searchField;
    private JComboBox<String> categoryFilterBox;

    public PasswordManagerFrame(File file, String masterPassword) {
        this.file = file;
        this.masterPassword = masterPassword;

        setTitle("Password Manager");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        setIconImage(new ImageIcon(getClass().getClassLoader().getResource("icon.png")).getImage());

        JPanel inputPanel = new JPanel(new GridLayout(2, 6, 5, 5));
        nameField = new JTextField();
        websiteField = new JTextField();
        categoryField = new JTextField();
        passwordField = new JTextField();
        locationField = new JTextField();
        JButton addButton = new JButton("Add");

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(new JLabel("Website:"));
        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(new JLabel("Password:"));
        inputPanel.add(new JLabel("Location:"));
        inputPanel.add(new JLabel(""));
        inputPanel.add(nameField);
        inputPanel.add(websiteField);
        inputPanel.add(categoryField);
        inputPanel.add(passwordField);
        inputPanel.add(locationField);
        inputPanel.add(addButton);

        JPanel topPanel = new JPanel(new BorderLayout());
        searchField = new JTextField(20);
        categoryFilterBox = new JComboBox<>();
        categoryFilterBox.addItem("All");

        JPanel filterPanel = new JPanel(new FlowLayout());
        filterPanel.add(new JLabel("Search:"));
        filterPanel.add(searchField);
        filterPanel.add(new JLabel("Category:"));
        filterPanel.add(categoryFilterBox);

        JButton deleteCategoryBtn = new JButton("Delete Category");
        JButton generateBtn = new JButton("Generate Password");

        filterPanel.add(deleteCategoryBtn);
        filterPanel.add(generateBtn);
        topPanel.add(filterPanel, BorderLayout.CENTER);
        topPanel.add(inputPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"Name", "Website", "Category", "Password", "Location", "Timestamp"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadData();
        updateTable();

        addButton.addActionListener(e -> {
            if (nameField.getText().isEmpty() || passwordField.getText().isEmpty()) return;
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            PasswordEntry entry = new PasswordEntry(
                    nameField.getText(),
                    websiteField.getText(),
                    categoryField.getText(),
                    passwordField.getText(),
                    locationField.getText(),
                    timestamp
            );
            entries.add(entry);
            categories.add(entry.getCategory());
            saveData();
            updateTable();
            clearFields();
        });

        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { updateTable(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { updateTable(); }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { updateTable(); }
        });

        categoryFilterBox.addActionListener(e -> updateTable());

        deleteCategoryBtn.addActionListener(e -> {
            String selected = (String) categoryFilterBox.getSelectedItem();
            if (selected != null && !selected.equals("All")) {
                entries.removeIf(entry -> entry.getCategory().equals(selected));
                categories.remove(selected);
                saveData();
                updateTable();
                List<String> sortedCats = new ArrayList<>(categories);
                Collections.sort(sortedCats);
                sortedCats.add(0, "All");
                categoryFilterBox.setModel(new DefaultComboBoxModel<>(sortedCats.toArray(new String[0])));
                categoryFilterBox.setSelectedItem("All");
            }
        });

        generateBtn.addActionListener(e -> new GeneratePasswordFrame(passwordField));
        setVisible(true);
    }

    private void clearFields() {
        nameField.setText("");
        websiteField.setText("");
        categoryField.setText("");
        passwordField.setText("");
        locationField.setText("");
    }

    private void loadData() {
        entries = FileUtils.load(file, masterPassword);
        for (PasswordEntry e : entries) {
            categories.add(e.getCategory());
        }
    }

    private void saveData() {
        FileUtils.save(entries, file, masterPassword);
    }

    private void updateTable() {
        tableModel.setRowCount(0);
        String search = searchField.getText().toLowerCase();
        String category = (String) categoryFilterBox.getSelectedItem();
        Set<String> newCats = new HashSet<>();
        newCats.add("All");

        for (PasswordEntry e : entries) {
            newCats.add(e.getCategory());
            boolean matchesSearch = e.getName().toLowerCase().contains(search);
            boolean matchesCat = category.equals("All") || e.getCategory().equals(category);
            if (matchesSearch && matchesCat) {
                tableModel.addRow(new Object[]{
                        e.getName(), e.getWebsite(), e.getCategory(), e.getPassword(), e.getLocation(), e.getTimestamp()
                });
            }
        }

        List<String> sortedCats = new ArrayList<>(newCats);
        Collections.sort(sortedCats);
        categoryFilterBox.setModel(new DefaultComboBoxModel<>(sortedCats.toArray(new String[0])));
        categoryFilterBox.setSelectedItem(category);
    }
}
