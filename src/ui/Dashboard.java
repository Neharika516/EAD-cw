package ui;

import javax.swing.*;
import java.awt.*;
import reports.ReportViewer;

public class Dashboard extends JFrame {

    private final JPanel contentPanel;
    private int userId;
    private String name;
    private String role;
    private String email;
    private String phone;
    private String address;
    private String username;
    private String password;

    public Dashboard(int userId, String name, String email, String phone,
                     String address, String username, String password, String role) {

        this.userId = userId;
        this.name = name;
        this.role = role;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.username = username;
        this.password = password;

        setTitle("Loan Management System - Dashboard");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== HEADER =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(33, 150, 243));
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel welcome = new JLabel("Welcome, " + name + "!");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 26));
        welcome.setForeground(Color.WHITE);

        // Buttons panel in header
        JPanel headerButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        headerButtons.setOpaque(false);

        JButton profileBtn = new JButton("👤 Profile");
        profileBtn.setBackground(new Color(3, 169, 244));
        profileBtn.setForeground(Color.WHITE);
        profileBtn.setFont(new Font("Segoe UI Emoji", Font.BOLD, 14));
        profileBtn.setFocusPainted(false);

        JButton settingsBtn = new JButton("⚙ Settings");
        settingsBtn.setBackground(new Color(76, 175, 80));
        settingsBtn.setForeground(Color.WHITE);
        settingsBtn.setFont(new Font("Segoe UI Emoji", Font.BOLD, 14));
        settingsBtn.setFocusPainted(false);

        JButton helpBtn = new JButton("❗ Help");
        helpBtn.setBackground(new Color(255, 152, 0));
        helpBtn.setForeground(Color.WHITE);
        helpBtn.setFont(new Font("Segoe UI Emoji", Font.BOLD, 14));
        helpBtn.setFocusPainted(false);

        // Logout as label with red color
        JLabel logoutLabel = new JLabel("Logout");
        logoutLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        logoutLabel.setForeground(new Color(244, 67, 54));
        logoutLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        logoutLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                dispose();
                new Login();
            }
        });

        headerButtons.add(profileBtn);
        headerButtons.add(settingsBtn);
        headerButtons.add(helpBtn);
        headerButtons.add(logoutLabel);

        header.add(welcome, BorderLayout.WEST);
        header.add(headerButtons, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ===== CENTER PANEL =====
        contentPanel = new JPanel(new GridLayout(1, 4, 30, 30));
        contentPanel.setBackground(new Color(240, 248, 255));
        add(contentPanel, BorderLayout.CENTER);

        createCards();

        // ===== HEADER BUTTON ACTIONS =====
        profileBtn.addActionListener(e -> showProfilePanel());
        settingsBtn.addActionListener(e -> showSettingsPanel());
        helpBtn.addActionListener(e -> showHelpPanel());

        setVisible(true);
    }

    // ===== CREATE DASHBOARD CARDS =====
    private void createCards() {

        contentPanel.removeAll(); // clear

        String[] names = {"Apply Loan", "Review Loan", "Loan Status", "Reports"};
        String[] icons = {"💳", "📝", "📊", "📈"};

        Color[] colors = {
                new Color(3, 169, 244),
                new Color(76, 175, 80),
                new Color(156, 39, 176),
                new Color(255, 152, 0)
        };

        for (int i = 0; i < names.length; i++) {

            String text = names[i];

            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(colors[i]);
            card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            card.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JLabel icon = new JLabel(icons[i], SwingConstants.CENTER);
            icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));
            icon.setForeground(Color.WHITE);

            JLabel label = new JLabel(text, SwingConstants.CENTER);
            label.setFont(new Font("Segoe UI", Font.BOLD, 20));
            label.setForeground(Color.WHITE);

            card.add(icon, BorderLayout.CENTER);
            card.add(label, BorderLayout.SOUTH);

            int index = i;

            card.addMouseListener(new java.awt.event.MouseAdapter() {

                public void mouseEntered(java.awt.event.MouseEvent e) {
                    card.setBackground(colors[index].darker());
                }

                public void mouseExited(java.awt.event.MouseEvent e) {
                    card.setBackground(colors[index]);
                }

                public void mouseClicked(java.awt.event.MouseEvent e) {

                    if (text.equals("Apply Loan")) {
                        new LoanApplication(userId, name);

                    } else if (text.equals("Review Loan")) {
                        new LoanReview(role);

                    } else if (text.equals("Loan Status")) {
                        new LoanStatus(userId);

                    } else if (text.equals("Reports")) {
                        showReportsPanel();
                    }
                }
            });

            contentPanel.add(card);
        }

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ===== REPORT BUTTONS PANEL =====
    private void showReportsPanel() {

        contentPanel.removeAll();
        contentPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 40, 100));

        JButton summary = new JButton("📄 Loan Summary Report");
        summary.setBackground(new Color(33, 150, 243));
        summary.setForeground(Color.WHITE);
        summary.setFont(new Font("Segoe UI", Font.BOLD, 16));
        summary.setFocusPainted(false);

        JButton detailed = new JButton("📑 Loan Detailed Report");
        detailed.setBackground(new Color(76, 175, 80));
        detailed.setForeground(Color.WHITE);
        detailed.setFont(new Font("Segoe UI", Font.BOLD, 16));
        detailed.setFocusPainted(false);

        JButton back = new JButton("⬅ Back");
        back.setBackground(new Color(244, 67, 54));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI Emoji", Font.BOLD, 16)); // ✅ important
        back.setFocusPainted(false);

        summary.addActionListener(e -> ReportViewer.showLoanSummaryReport());
        detailed.addActionListener(e -> ReportViewer.showLoanDetailedReport());
        back.addActionListener(e -> {
            contentPanel.setLayout(new GridLayout(1, 4, 30, 30));
            createCards();
        });

        contentPanel.add(summary);
        contentPanel.add(detailed);
        contentPanel.add(back);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ===== PROFILE PANEL =====
    private void showProfilePanel() {

        contentPanel.removeAll();
        contentPanel.setLayout(new GridLayout(7, 2, 10, 10));

        contentPanel.add(new JLabel("Full Name:"));
        contentPanel.add(new JLabel(name));

        contentPanel.add(new JLabel("Email:"));
        contentPanel.add(new JLabel(email));

        contentPanel.add(new JLabel("Phone:"));
        contentPanel.add(new JLabel(phone));

        contentPanel.add(new JLabel("Address:"));
        contentPanel.add(new JLabel(address));

        contentPanel.add(new JLabel("Username:"));
        contentPanel.add(new JLabel(username));

        contentPanel.add(new JLabel("Role:"));
        contentPanel.add(new JLabel(role));

        JButton back = new JButton("⬅ Back");
        back.setBackground(new Color(244, 67, 54));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI", Font.BOLD, 16));
        back.setFocusPainted(false);

        back.addActionListener(e -> {
            contentPanel.setLayout(new GridLayout(1, 4, 30, 30));
            createCards();
        });

        contentPanel.add(back);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ===== SETTINGS PANEL =====
    private void showSettingsPanel() {

        contentPanel.removeAll();
        contentPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 50));

        JLabel lbl = new JLabel("Change Password:");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JTextField passField = new JPasswordField(15);

        JButton save = new JButton("Save");
        save.setBackground(new Color(76, 175, 80));
        save.setForeground(Color.WHITE);
        save.setFont(new Font("Segoe UI", Font.BOLD, 16));
        save.setFocusPainted(false);

        save.addActionListener(e -> {
            password = passField.getText();
            JOptionPane.showMessageDialog(this, "Password changed successfully!");
        });

        JButton back = new JButton("⬅ Back");
        back.setBackground(new Color(244, 67, 54));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI", Font.BOLD, 16));
        back.setFocusPainted(false);

        back.addActionListener(e -> {
            contentPanel.setLayout(new GridLayout(1, 4, 30, 30));
            createCards();
        });

        contentPanel.add(lbl);
        contentPanel.add(passField);
        contentPanel.add(save);
        contentPanel.add(back);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ===== HELP PANEL =====
    private void showHelpPanel() {

        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout());

        JTextArea helpText = new JTextArea(
                "Instructions:\n\n" +
                        "1. Apply Loan: Fill your loan application.\n" +
                        "2. Review Loan: Admin only, approve or reject loans.\n" +
                        "3. Loan Status: Check your loan application status.\n" +
                        "4. Reports: View summary or detailed reports.\n" +
                        "5. Profile: See your account details.\n" +
                        "6. Settings: Change your password.\n\n" +
                        "Use the Back button to return to main dashboard."
        );
        helpText.setEditable(false);
        helpText.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        helpText.setBackground(new Color(240, 248, 255));

        JButton back = new JButton("⬅ Back");
        back.setBackground(new Color(244, 67, 54));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI", Font.BOLD, 16));
        back.setFocusPainted(false);
        back.addActionListener(e -> {
            contentPanel.setLayout(new GridLayout(1, 4, 30, 30));
            createCards();
        });

        JPanel bottom = new JPanel();
        bottom.add(back);
        bottom.setBackground(new Color(240, 248, 255));

        contentPanel.add(new JScrollPane(helpText), BorderLayout.CENTER);
        contentPanel.add(bottom, BorderLayout.SOUTH);

        contentPanel.revalidate();
        contentPanel.repaint();
    }
}