package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import DBConnection.DBConnection;

public class Register extends JFrame {

    public Register() {
        setTitle("User Registration - Loan Management System");
        setSize(550, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // --- Heading ---
        JLabel heading = new JLabel("User Registration", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(new Color(30, 144, 255));
        gbc.gridwidth = 2;
        add(heading, gbc);
        gbc.gridwidth = 1;

        // --- Full Name ---
        gbc.gridy++;
        add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1;
        JTextField nameField = new JTextField(15);
        add(nameField, gbc);

        // --- Email ---
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        JTextField emailField = new JTextField(15);
        add(emailField, gbc);

        // --- Phone ---
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Phone Number:"), gbc);
        gbc.gridx = 1;
        JTextField phoneField = new JTextField(15);
        add(phoneField, gbc);

        // --- Address ---
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Address:"), gbc);
        gbc.gridx = 1;
        JTextArea addressField = new JTextArea(3, 15);
        add(new JScrollPane(addressField), gbc);

        // --- Username ---
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        JTextField usernameField = new JTextField(15);
        add(usernameField, gbc);

        // --- Password ---
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        JPasswordField passwordField = new JPasswordField(15);
        add(passwordField, gbc);

        // --- Confirm Password ---
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Confirm Password:"), gbc);
        gbc.gridx = 1;
        JPasswordField confirmPasswordField = new JPasswordField(15);
        add(confirmPasswordField, gbc);

        // --- Register Button ---
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        JButton registerButton = new JButton("Register");
        registerButton.setBackground(new Color(255, 140, 0));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Arial", Font.BOLD, 20));
        registerButton.setFocusPainted(false);
        registerButton.setOpaque(true);
        registerButton.setBorderPainted(false);

        add(registerButton, gbc);

        // --- Action ---
        registerButton.addActionListener(e -> {

            String name = nameField.getText();
            String email = emailField.getText();
            String phone = phoneField.getText();
            String address = addressField.getText();
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            String confirmPassword = new String(confirmPasswordField.getPassword());

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() ||
                    address.isEmpty() || username.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please fill all fields!");

            } else if (!password.equals(confirmPassword)) {

                JOptionPane.showMessageDialog(this, "Passwords do not match!");

            } else {

                try {
                    Connection con = DBConnection.getConnection();

                    String sql = "INSERT INTO users (name, email, phone, address, username, password) VALUES (?, ?, ?, ?, ?, ?)";
                    PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

                    ps.setString(1, name);
                    ps.setString(2, email);
                    ps.setString(3, phone);
                    ps.setString(4, address);
                    ps.setString(5, username);
                    ps.setString(6, password);

                    ps.executeUpdate();

                    // ✅ GET USER ID
                    ResultSet rs = ps.getGeneratedKeys();
                    int userId = 0;

                    if (rs.next()) {
                        userId = rs.getInt(1);
                    }

                    JOptionPane.showMessageDialog(this, "Registration Successful!");

                    dispose();

                    // ✅ FIXED CALL
                    new Dashboard(userId, name, email, phone, address, username, password, "user");

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Register();
    }
}