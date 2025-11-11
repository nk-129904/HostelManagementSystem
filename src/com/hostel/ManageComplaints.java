package com.hostel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ManageComplaints extends JFrame {

    JTable table;
    DefaultTableModel model;
    JButton btnDelete, btnBack;

    public ManageComplaints() {

        setTitle("Manage Complaints");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"ID", "Roll", "Complaint"}, 0);
        table = new JTable(model);

        loadComplaints();

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new GridLayout(1, 2, 10, 10));

        btnDelete = new JButton("Delete Selected");
        btnBack = new JButton("Back");

        bottom.add(btnBack);
        bottom.add(btnDelete);
        add(bottom, BorderLayout.SOUTH);

        btnDelete.addActionListener(e -> deleteComplaint());
        btnBack.addActionListener(e -> dispose());

        setVisible(true);
    }

    private void loadComplaints() {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM complaints");
            ResultSet rs = ps.executeQuery();
            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("roll"),
                        rs.getString("complaint")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading complaints: " + e.getMessage());
        }
    }

    private void deleteComplaint() {
        int selected = table.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Select a complaint to delete.");
            return;
        }

        int idToDelete = (int) model.getValueAt(selected, 0);

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM complaints WHERE id=?");
            ps.setInt(1, idToDelete);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Deleted ✅");
            loadComplaints();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error deleting complaint: " + e.getMessage());
        }
    }
}
