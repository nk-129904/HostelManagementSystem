package com.hostel;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentComplaint extends JFrame {

    private String studentRoll;

    JTextArea taComplaint;
    JButton btnSubmit, btnBack;

    public StudentComplaint(String roll) {

        this.studentRoll = roll; // received from StudentDashboard

        setTitle("Submit Complaint");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        taComplaint = new JTextArea();
        taComplaint.setFont(new Font("Arial", Font.PLAIN, 16));
        add(new JScrollPane(taComplaint), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new GridLayout(1, 2, 10, 10));
        btnSubmit = new JButton("Submit");
        btnBack = new JButton("Back");

        bottom.add(btnBack);
        bottom.add(btnSubmit);

        add(bottom, BorderLayout.SOUTH);

        // Submit to database
        btnSubmit.addActionListener(e -> {
            String complaint = taComplaint.getText().trim();
            if (complaint.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter complaint.");
                return;
            }
            try (Connection con = DBConnection.getConnection()) {
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO complaints(roll, complaint) VALUES (?, ?)");
                ps.setString(1, studentRoll);
                ps.setString(2, complaint);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Complaint submitted ✅");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnBack.addActionListener(e -> dispose());

        setVisible(true);
    }
}
