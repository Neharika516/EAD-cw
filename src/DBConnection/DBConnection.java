package DBConnection;

import java.sql.*;
import javax.swing.*;

public class DBConnection {

    // ✅ Correct JDBC URL for MySQL Connector talking to MariaDB
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/loan_management?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";       // Your DB username
    private static final String PASSWORD = "";       // Your DB password

    private static Connection con = null;

    // --- Get DB connection ---
    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                // Load MySQL Connector driver
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    System.out.println("✅ MySQL Driver loaded successfully!");
                } catch (ClassNotFoundException e) {
                    JOptionPane.showMessageDialog(null, "❌ MySQL Driver not found!\nAdd mysql-connector-java.jar");
                    e.printStackTrace();
                    return null;
                }

                // Connect to database
                con = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Database connected successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "❌ Database connection failed!\n" + e.getMessage());
            return null;
        }
        return con;
    }

    // --- INSERT ---
    public static void insert(String sql, Object... params) {
        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            if (ps == null) return;
            for (int i = 0; i < params.length; i++) ps.setObject(i + 1, params[i]);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "❌ Insert failed!\n" + e.getMessage());
        }
    }

    // --- UPDATE ---
    public static void update(String sql, Object... params) {
        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            if (ps == null) return;
            for (int i = 0; i < params.length; i++) ps.setObject(i + 1, params[i]);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "❌ Update failed!\n" + e.getMessage());
        }
    }

    // --- DELETE ---
    public static void delete(String sql, Object... params) {
        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            if (ps == null) return;
            for (int i = 0; i < params.length; i++) ps.setObject(i + 1, params[i]);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "❌ Delete failed!\n" + e.getMessage());
        }
    }

    // --- SELECT ---
    public static ResultSet select(String sql, Object... params) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(sql);
            if (ps == null) return null;
            for (int i = 0; i < params.length; i++) ps.setObject(i + 1, params[i]);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "❌ Select failed!\n" + e.getMessage());
        }
        return null;
    }

    // --- Quick test ---
    public static void main(String[] args) {
        Connection test = getConnection();
        if (test != null) System.out.println("Connection OK ✅");
        else System.out.println("Connection Failed ❌");
    }
}