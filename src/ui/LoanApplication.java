package ui;

import DBConnection.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class LoanApplication extends JFrame {

    public LoanApplication(int userId, String customerName) {

        setTitle("Loan Application Form");
        setSize(600, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== HEADER =====
        JPanel header = new JPanel();
        header.setBackground(new Color(33, 150, 243));
        header.setPreferredSize(new Dimension(600, 80));

        JLabel title = new JLabel("Apply for a Loan");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        header.add(title);
        add(header, BorderLayout.NORTH);

        // ===== FORM =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 248, 255));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;

        // Fields
        JTextField nameField = new JTextField(20);
        nameField.setText(customerName);
        nameField.setEditable(false);

        JComboBox<String> loanType = new JComboBox<>(new String[]{
                "Personal Loan", "Home Loan", "Car Loan", "Education Loan"
        });

        JTextField amount = new JTextField(20);
        JTextField tenure = new JTextField(20);
        JTextField income = new JTextField(20);

        JComboBox<String> employment = new JComboBox<>(new String[]{
                "Salaried", "Self-Employed", "Unemployed"
        });

        JTextField credit = new JTextField(20);

        // Labels & fields array
        String[] labels = {"Full Name:", "Loan Type:", "Amount:", "Tenure (Months):", "Annual Income:", "Employment:", "Credit Score:"};
        JComponent[] fields = {nameField, loanType, amount, tenure, income, employment, credit};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = row;
            formPanel.add(new JLabel(labels[i]), gbc);

            gbc.gridx = 1;
            formPanel.add(fields[i], gbc);
            row++;
        }

        // ===== BUTTON =====
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JButton submitBtn = new JButton("Submit Application");
        submitBtn.setBackground(new Color(76, 175, 80));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));

        formPanel.add(submitBtn, gbc);
        add(formPanel, BorderLayout.CENTER);

        // ===== ACTION =====
        submitBtn.addActionListener(e -> {
            try {
                // Remove commas before parsing numeric values
                String rawAmount = amount.getText().replace(",", "").trim();
                String rawIncome = income.getText().replace(",", "").trim();

                double loanAmount = Double.parseDouble(rawAmount);
                double annualIncome = Double.parseDouble(rawIncome);
                int loanTenure = Integer.parseInt(tenure.getText().trim());
                int creditScore = Integer.parseInt(credit.getText().trim());

                // ===== INSERT USING DBConnection =====
                DBConnection.insert(
                        "INSERT INTO loans (user_id, name, loan_type, amount, tenure, income, employment, credit_score, status) " +
                                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
                        userId,
                        nameField.getText(),
                        loanType.getSelectedItem().toString(),
                        loanAmount,
                        loanTenure,
                        annualIncome,
                        employment.getSelectedItem().toString(),
                        creditScore,
                        "Pending"
                );
                // ===== END INSERT =====

                JOptionPane.showMessageDialog(this, "✅ Application Submitted Successfully!");

                // Clear numeric fields
                amount.setText("");
                tenure.setText("");
                income.setText("");
                credit.setText("");

            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this,
                        "⚠ Please enter valid numeric values for Amount, Tenure, Income, and Credit Score (avoid letters or symbols).",
                        "Invalid Input",
                        JOptionPane.WARNING_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "❌ Error submitting loan application. Check database connection and table columns.");
            }
        });

        setVisible(true);
    }
}