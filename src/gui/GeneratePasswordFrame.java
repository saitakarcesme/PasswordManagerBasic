package gui;

import util.PasswordGenerator;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;

public class GeneratePasswordFrame extends JFrame {
    public GeneratePasswordFrame(JTextField targetField) {
        setTitle("Generate Password");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2));

        JCheckBox lettersBox = new JCheckBox("Include Letters", true);
        JCheckBox digitsBox = new JCheckBox("Include Digits", true);
        JCheckBox symbolsBox = new JCheckBox("Include Symbols", true);
        JTextField lengthField = new JTextField("12");

        JButton generateButton = new JButton("Generate");
        JTextField resultField = new JTextField();
        resultField.setEditable(false);
        JButton copyButton = new JButton("Copy");

        add(lettersBox);
        add(digitsBox);
        add(symbolsBox);
        add(new JLabel("Length:"));
        add(lengthField);
        add(generateButton);
        add(new JLabel("Result:"));
        add(resultField);
        add(copyButton);

        generateButton.addActionListener(e -> {
            try {
                int len = Integer.parseInt(lengthField.getText());
                String pwd = PasswordGenerator.generate(
                    lettersBox.isSelected(),
                    digitsBox.isSelected(),
                    symbolsBox.isSelected(),
                    len
                );
                resultField.setText(pwd);
                targetField.setText(pwd);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid length.");
            }
        });

        copyButton.addActionListener(e -> {
            StringSelection selection = new StringSelection(resultField.getText());
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
        });

        setVisible(true);
    }
}
