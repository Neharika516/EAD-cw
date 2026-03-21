package ui;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private String defaultUsername = "admin";
    private String defaultPassword = "1234";

    public Login() {

        setTitle("Login - Loan Management System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel heading = new JLabel("Login to Your Account", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(new Color(30, 144, 255));

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(heading, gbc);

        gbc.gridwidth = 1;

        // Username
        gbc.gridy = 1; gbc.gridx = 0;
        add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        JTextField usernameField = new JTextField(15);
        add(usernameField, gbc);

        // Password
        gbc.gridy = 2; gbc.gridx = 0;
        add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        JPasswordField passwordField = new JPasswordField(15);
        add(passwordField, gbc);

        // Login Button
        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 2;

        JButton loginButton = new JButton("Login");

        // ✅ GREEN STYLE
        loginButton.setBackground(new Color(76, 175, 80)); // green
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 18));
        loginButton.setFocusPainted(false);
        loginButton.setOpaque(true);
        loginButton.setBorderPainted(false);

        add(loginButton, gbc);

        // Action
        loginButton.addActionListener(e -> {

            String user = usernameField.getText();
            String pass = new String(passwordField.getPassword());

            String role;

            if (user.equals(defaultUsername) && pass.equals(defaultPassword)) {

                role = "admin";

                JOptionPane.showMessageDialog(this, "Admin Login Successful!");
                dispose();

                new Dashboard(0, "Admin", "admin@bank.com",
                        "0771234567", "Address",
                        user, pass, role);

            } else {

                role = "user";

                JOptionPane.showMessageDialog(this, "User Login");
                dispose();

                new Dashboard(1, "User", "user@mail.com",
                        "0770000000", "Address",
                        user, pass, role);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}