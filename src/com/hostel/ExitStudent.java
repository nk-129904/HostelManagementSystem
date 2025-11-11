package com.hostel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ExitStudent extends JFrame {

    JTable table;
    DefaultTableModel model;
    JButton btnExitStudent, btnBack;

    public ExitStudent() {

        setTitle("Exit / Remove Student");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table columns
        model = new DefaultTableModel(new String[]{"Roll", "Name", "Room", "Fees Status"}, 0);
        table = new JTable(model);

        loadStudents();  // Load active students from DB

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new GridLayout(1, 2, 10, 10));

        btnExitStudent = new JButton("Exit Student");
        btnBack = new JButton("Back to Dashboard");

        btnExitStudent.setBackground(new Color(255, 100, 100));
        btnExitStudent.setForeground(Color.WHITE);
        btnExitStudent.setFont(new Font("Arial", Font.BOLD, 18));

        btnBack.setFont(new Font("Arial", Font.BOLD, 18));

        btnPanel.add(btnExitStudent);
        btnPanel.add(btnBack);

        add(btnPanel, BorderLayout.SOUTH);

        // ✅ Exit student action
        btnExitStudent.addActionListener(e -> exitStudent());

        // ✅ Go back to dashboard
        btnBack.addActionListener(e -> {
            dispose();
            new AdminDashboard();
        });

        setVisible(true);
    }

    // ✅ Load all current students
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
            JOptionPane.showMessageDialog(this, "Error loading students: " + e.getMessage());
        }
    }

    // ✅ EXIT STUDENT LOGIC
    private void exitStudent() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "⚠ Please select a student first!");
            return;
        }

        String roll = model.getValueAt(selectedRow, 0).toString();
        String name = model.getValueAt(selectedRow, 1).toString();
        String room = model.getValueAt(selectedRow, 2).toString();
        String fees = model.getValueAt(selectedRow, 3).toString();

        try (Connection con = DBConnection.getConnection()) {

            // ✅ Move student into exit_history table
            PreparedStatement ps1 = con.prepareStatement(
                    "INSERT INTO exit_history(roll, name, room, fees_status) VALUES (?, ?, ?, ?)"
            );
            ps1.setString(1, roll);
            ps1.setString(2, name);
            ps1.setString(3, room);
            ps1.setString(4, fees);
            ps1.executeUpdate();

            // ✅ Remove from main students table
            PreparedStatement ps2 = con.prepareStatement("DELETE FROM students WHERE roll=?");
            ps2.setString(1, roll);
            ps2.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "✅ Student exited successfully!\nMoved to exit history.");

            dispose();
            new AdminDashboard(); // return back

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
