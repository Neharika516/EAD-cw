package ui;

import javax.swing.*;
import java.awt.*;

public class HomePage extends JFrame {

    public HomePage() {
        setTitle("Loan Management System");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Load background image
        String imagePath = "C:\\Users\\Neha\\Downloads\\Colorful Abstract Financial Investment Free Logo (1).jpg";
        ImageIcon originalIcon = new ImageIcon(imagePath);
        Image scaledImage = originalIcon.getImage().getScaledInstance(900, 500, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel backgroundLabel = new JLabel(scaledIcon);
        backgroundLabel.setLayout(new BorderLayout()); // allows adding components
        add(backgroundLabel, BorderLayout.CENTER);

        // Top panel for Home icon
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false); // transparent so image is visible

        // Home icon button
        ImageIcon homeIcon = new ImageIcon("C:\\Users\\Neha\\Pictures\\Screenshots\\home.png"); // small home icon image
        Image scaledHome = homeIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        JButton homeButton = new JButton(new ImageIcon(scaledHome));
        homeButton.setBorder(null);
        homeButton.setContentAreaFilled(false);
        homeButton.setFocusPainted(false);
        topPanel.add(homeButton);

        backgroundLabel.add(topPanel, BorderLayout.NORTH);

        // Buttons panel at bottom
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(true);
        buttonPanel.setBackground(new Color(0, 0, 0, 150));
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 20));

        JButton loginButton = new JButton("Login");
        styleButton(loginButton, new Color(0, 128, 0));
        JButton registerButton = new JButton("Register");
        styleButton(registerButton, new Color(255, 140, 0));

        // Open Login window when Login clicked
        loginButton.addActionListener(e -> new Login());
        registerButton.addActionListener(e -> new Register());
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        backgroundLabel.add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // Style buttons with solid background and clear letters
    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Arial", Font.BOLD, 26));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(180, 70));
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        button.setOpaque(true);
        button.setContentAreaFilled(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HomePage::new);
    }
}