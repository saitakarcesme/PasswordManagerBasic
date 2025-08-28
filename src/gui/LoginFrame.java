package gui;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Password Manager - Login");
        setSize(600, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        setIconImage(new ImageIcon(getClass().getClassLoader().getResource("icon.png")).getImage());

        JLabel titleLabel = new JLabel("Enter Master Password", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0));

        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(new Font("SansSerif", Font.PLAIN, 18));
        passwordField.setMaximumSize(new Dimension(300, 40));

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));
        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(titleLabel);
        centerPanel.add(passwordField);
        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(Box.createVerticalGlue());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton openButton = new JButton("Open Existing File");
        JButton createButton = new JButton("Create New File");
        openButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        createButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        buttonPanel.add(openButton);
        buttonPanel.add(createButton);

        add(centerPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        final File[] selectedFile = {null};

        openButton.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                selectedFile[0] = chooser.getSelectedFile();
                dispose();
                new PasswordManagerFrame(selectedFile[0], new String(passwordField.getPassword()));
            }
        });

        createButton.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                selectedFile[0] = chooser.getSelectedFile();
                dispose();
                new PasswordManagerFrame(selectedFile[0], new String(passwordField.getPassword()));
            }
        });

        setVisible(true);
    }
}
