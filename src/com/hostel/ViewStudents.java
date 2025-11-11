package com.hostel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewStudents extends JFrame {

    JTable table;
    DefaultTableModel model;
    JButton btnBack;

    public ViewStudents() {

        setTitle("View All Students");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"Roll", "Name", "Room", "Fees Status"}, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        btnBack = new JButton("Back to Dashboard");
        btnBack.setFont(new Font("Arial", Font.BOLD, 18));

        add(btnBack, BorderLayout.SOUTH);

        btnBack.addActionListener(e -> {
            dispose();
            new AdminDashboard();
        });

        loadStudents();
        setVisible(true);
    }

    private void loadStudents() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM students");
             ResultSet rs = ps.executeQuery()) {

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("roll"),
                        rs.getString("name"),
                        rs.getString("room"),
                        rs.getString("fees_status")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error loading students: " + e.getMessage());
        }
    }
}
