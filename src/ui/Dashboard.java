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

        profileBtn.addActionListener(e -> showProfilePanel());
        settingsBtn.addActionListener(e -> showSettingsPanel());
        helpBtn.addActionListener(e -> showHelpPanel());

        setVisible(true);
    }

    // ===== DASHBOARD CARDS =====
    private void createCards() {

        contentPanel.removeAll();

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
            icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 60));
            icon.setForeground(Color.WHITE);

            JLabel label = new JLabel(text, SwingConstants.CENTER);
            label.setFont(new Font("Segoe UI", Font.BOLD, 22));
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

    // ===== ✨ ENHANCED REPORT PANEL =====
    private void showReportsPanel() {

        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout());
        contentPanel.setBackground(new Color(240, 248, 255));

        // ===== HEADING =====
        JLabel heading = new JLabel("📊 View Reports", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI Emoji", Font.BOLD, 40));
        heading.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));

        // ===== BUTTON AREA =====
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 40, 20, 40);

        JButton summary = new JButton("<html><center>📄<br><b>Loan Summary</b></center></html>");
        summary.setPreferredSize(new Dimension(300, 180));
        summary.setBackground(new Color(255, 235, 59)); // yellow
        summary.setForeground(Color.BLACK);
        summary.setFont(new Font("Segoe UI Emoji", Font.BOLD, 24));
        summary.setFocusPainted(false);

        JButton detailed = new JButton("<html><center>📑<br><b>Loan Detailed</b></center></html>");
        detailed.setPreferredSize(new Dimension(300, 180));
        detailed.setBackground(new Color(255, 105, 180)); // pink
        detailed.setForeground(Color.WHITE);
        detailed.setFont(new Font("Segoe UI Emoji", Font.BOLD, 24));
        detailed.setFocusPainted(false);

        JButton back = new JButton("← Back");
        back.setBackground(new Color(244, 67, 54));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI", Font.BOLD, 18));
        back.setFocusPainted(false);

        gbc.gridx = 0;
        gbc.gridy = 0;
        centerPanel.add(summary, gbc);

        gbc.gridx = 1;
        centerPanel.add(detailed, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        centerPanel.add(back, gbc);

        summary.addActionListener(e -> ReportViewer.showLoanSummaryReport());
        detailed.addActionListener(e -> ReportViewer.showLoanDetailedReport());

        back.addActionListener(e -> {
            contentPanel.setLayout(new GridLayout(1, 4, 30, 30));
            createCards();
        });

        contentPanel.add(heading, BorderLayout.NORTH);
        contentPanel.add(centerPanel, BorderLayout.CENTER);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ===== PROFILE PANEL =====
    private void showProfilePanel() {
        contentPanel.removeAll();
        contentPanel.setLayout(new GridBagLayout());
        contentPanel.setBackground(new Color(230, 245, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 25, 15, 25);

        JLabel title = new JLabel("👤 My Profile");
        title.setFont(new Font("Segoe UI Emoji", Font.BOLD, 32));
        title.setForeground(new Color(33, 150, 243));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 30, 0);
        contentPanel.add(title, gbc);

        String[][] details = {
                {"Full Name:", name},
                {"Email:", email},
                {"Phone:", phone},
                {"Address:", address},
                {"Username:", username},
                {"Role:", role}
        };

        gbc.insets = new Insets(15, 25, 15, 25);
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        for (String[] detail : details) {

            JLabel key = new JLabel(detail[0]);
            key.setFont(new Font("Segoe UI", Font.BOLD, 18));

            JLabel val = new JLabel(detail[1]);
            val.setFont(new Font("Segoe UI", Font.PLAIN, 18));

            gbc.gridx = 0;
            contentPanel.add(key, gbc);

            gbc.gridx = 1;
            contentPanel.add(val, gbc);

            gbc.gridy++;
        }

        JButton back = new JButton("← Back");
        back.setBackground(new Color(244, 67, 54));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI", Font.BOLD, 18));
        back.setFocusPainted(false);

        back.addActionListener(e -> {
            contentPanel.setLayout(new GridLayout(1, 4, 30, 30));
            createCards();
        });

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        contentPanel.add(back, gbc);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ===== SETTINGS PANEL =====
    private void showSettingsPanel() {
        contentPanel.removeAll();
        contentPanel.setLayout(new GridBagLayout());
        contentPanel.setBackground(new Color(245, 255, 230));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 25, 20, 25);

        JLabel title = new JLabel("⚙ Settings");
        title.setFont(new Font("Segoe UI Emoji", Font.BOLD, 32));
        title.setForeground(new Color(76, 175, 80));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 40, 0);
        contentPanel.add(title, gbc);

        JLabel passwordLabel = new JLabel("New Password:");
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        JPasswordField passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 18));

        JButton changeBtn = new JButton("Change Password");
        changeBtn.setBackground(new Color(33, 150, 243));
        changeBtn.setForeground(Color.WHITE);
        changeBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        changeBtn.setFocusPainted(false);

        changeBtn.addActionListener(e -> {
            String newPass = new String(passwordField.getPassword());
            if (!newPass.isEmpty()) {
                password = newPass;
                JOptionPane.showMessageDialog(this, "Password changed successfully!");
                passwordField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Enter a valid password.");
            }
        });

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        contentPanel.add(passwordLabel, gbc);

        gbc.gridx = 1;
        contentPanel.add(passwordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        contentPanel.add(changeBtn, gbc);

        JButton back = new JButton("← Back");
        back.setBackground(new Color(244, 67, 54));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI", Font.BOLD, 18));
        back.setFocusPainted(false);

        back.addActionListener(e -> {
            contentPanel.setLayout(new GridLayout(1, 4, 30, 30));
            createCards();
        });

        gbc.gridy = 3;
        contentPanel.add(back, gbc);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ===== HELP PANEL =====
    private void showHelpPanel() {
        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout());
        contentPanel.setBackground(new Color(255, 248, 230));

        JLabel title = new JLabel("❗ Help", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI Emoji", Font.BOLD, 32));
        title.setForeground(new Color(255, 152, 0));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JTextArea instructions = new JTextArea(
                "1. Apply Loan: Fill the form to apply for a loan.\n" +
                        "2. Review Loan: Managers can review pending loans.\n" +
                        "3. Loan Status: Check the status of your loans.\n" +
                        "4. Reports: View summary or detailed reports.\n" +
                        "5. Profile: View your profile information.\n" +
                        "6. Settings: Change your password.\n\n" +
                        "For further assistance, contact support."
        );
        instructions.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        instructions.setEditable(false);
        instructions.setBackground(new Color(255, 248, 230));

        JButton back = new JButton("← Back");
        back.setBackground(new Color(244, 67, 54));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI", Font.BOLD, 18));
        back.setFocusPainted(false);
        back.addActionListener(e -> {
            contentPanel.setLayout(new GridLayout(1, 4, 30, 30));
            createCards();
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(255, 248, 230));
        bottomPanel.add(back);

        contentPanel.add(title, BorderLayout.NORTH);
        contentPanel.add(instructions, BorderLayout.CENTER);
        contentPanel.add(bottomPanel, BorderLayout.SOUTH);

        contentPanel.revalidate();
        contentPanel.repaint();
    }
}