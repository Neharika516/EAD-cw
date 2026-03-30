package ui;

import DBConnection.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class LoanStatus extends JFrame {

    public LoanStatus(int userId) {

        setTitle("My Loans");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // HEADER
        JPanel header = new JPanel();
        header.setBackground(new Color(33, 150, 243));
        header.setPreferredSize(new Dimension(900, 70));

        JLabel title = new JLabel("My Loan Status");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        header.add(title);
        add(header, BorderLayout.NORTH);

        // TABLE
        String[] cols = {"Type", "Amount", "Tenure", "Income", "Employment", "Credit", "Status"};

        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        try {
            // ===== SELECT USING DBConnection =====
            ResultSet rs = DBConnection.select(
                    "SELECT * FROM loans WHERE user_id=?",
                    userId
            );
            // ===== END SELECT =====

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("loan_type"),
                        rs.getDouble("amount"),
                        rs.getInt("tenure"),
                        rs.getDouble("income"),
                        rs.getString("employment"),
                        rs.getInt("credit_score"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }
}