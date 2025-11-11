package com.hostel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewHistory extends JFrame {

    JTable table;
    DefaultTableModel model;
    JButton btnBack;

    public ViewHistory() {

        setTitle("Exited Students History");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table headings
        model = new DefaultTableModel(new String[]{"Roll", "Name", "Room", "Fees Status", "Exit Date"}, 0);
        table = new JTable(model);

        loadExitHistory();  // Load exit history from DB

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Back button
        btnBack = new JButton("Back to Dashboard");
        btnBack.setFont(new Font("Arial", Font.BOLD, 18));

        btnBack.addActionListener(e -> {
            dispose();
            new AdminDashboard();
        });

        add(btnBack, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ✅ Load exit history data from DB
    private void loadExitHistory() {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT roll, name, room, fees_status, exit_date FROM exit_history ORDER BY exit_date DESC"
             );
             ResultSet rs = ps.executeQuery()) {

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("roll"),
                        rs.getString("name"),
                        rs.getString("room"),
                        rs.getString("fees_status"),
                        rs.getString("exit_date")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error Loading History: " + e.getMessage());
        }
    }
}
