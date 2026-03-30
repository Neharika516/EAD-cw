package ui;

import DBConnection.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class LoanReview extends JFrame {

    DefaultTableModel model;
    JTable table;
    JButton approve, reject;
    String role;

    public LoanReview(String role) {

        this.role = role;

        setTitle("Loan Review Panel");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // HEADER
        JPanel header = new JPanel();
        header.setBackground(new Color(255, 152, 0));

        JLabel title = new JLabel("Loan Approval System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        header.add(title);
        add(header, BorderLayout.NORTH);

        // TABLE
        String[] cols = {
                "ID","Name","Type","Amount","Tenure",
                "Income","Employment","Credit","Status"
        };

        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        table.setRowHeight(25);

        add(new JScrollPane(table), BorderLayout.CENTER);

        loadData();

        // BUTTONS
        JPanel bottom = new JPanel();

        approve = new JButton("Approve");
        approve.setBackground(new Color(76, 175, 80));
        approve.setForeground(Color.WHITE);

        reject = new JButton("Reject");
        reject.setBackground(new Color(244, 67, 54));
        reject.setForeground(Color.WHITE);

        // ===== DELETE BUTTON (COLOR UPDATED TO DARK GRAY) =====
        JButton delete = new JButton("Delete");
        delete.setBackground(new Color(66, 66, 66)); // dark gray
        delete.setForeground(Color.WHITE);

        bottom.add(approve);
        bottom.add(reject);
        bottom.add(delete);

        add(bottom, BorderLayout.SOUTH);

        // PERMISSION
        if (!role.equalsIgnoreCase("admin")) {
            approve.setEnabled(false);
            reject.setEnabled(false);
            delete.setEnabled(false);
        }

        approve.addActionListener(e -> updateStatus("Approved"));
        reject.addActionListener(e -> updateStatus("Rejected"));
        delete.addActionListener(e -> deleteLoan());

        setVisible(true);
    }

    private void loadData() {
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM loans");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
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
    }

    private void updateStatus(String status) {

        if (!role.equalsIgnoreCase("admin")) {
            JOptionPane.showMessageDialog(this, "Access Denied!");
            return;
        }

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select row!");
            return;
        }

        try {
            int id = (int) model.getValueAt(row, 0);

            // ===== UPDATE USING DBConnection =====
            DBConnection.update(
                    "UPDATE loans SET status=? WHERE id=?",
                    status,
                    id
            );
            // ===== END UPDATE =====

            model.setValueAt(status, row, 8);

            JOptionPane.showMessageDialog(this, "Updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteLoan() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select row!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            int id = (int) model.getValueAt(row, 0);

            // ===== DELETE USING DBConnection =====
            DBConnection.delete(
                    "DELETE FROM loans WHERE id=?",
                    id
            );
            // ===== END DELETE =====

            model.removeRow(row);

            JOptionPane.showMessageDialog(this, "Deleted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}