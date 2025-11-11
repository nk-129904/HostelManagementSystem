package com.hostel;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddStudent extends JFrame {

    JTextField tfName, tfRoll, tfRoom;
    JComboBox<String> cbFees;
    JPasswordField tfPassword;
    JButton btnSave, btnBack;

    public AddStudent() {

        setTitle("Add Student");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 10, 10));

        JLabel lblName = new JLabel("Student Name:");
        JLabel lblRoll = new JLabel("Roll No:");
        JLabel lblRoom = new JLabel("Room No:");
        JLabel lblFees = new JLabel("Fees Status:");
        JLabel lblPassword = new JLabel("Password:");

        tfName = new JTextField();
        tfRoll = new JTextField();
        tfRoom = new JTextField();

        cbFees = new JComboBox<>(new String[]{"Paid", "Pending"});

        tfPassword = new JPasswordField();

        btnSave = new JButton("Add Student");
        btnBack = new JButton("Back");

        add(lblName); add(tfName);
        add(lblRoll); add(tfRoll);
        add(lblRoom); add(tfRoom);
        add(lblFees); add(cbFees);
        add(lblPassword); add(tfPassword);
        add(btnBack); add(btnSave);

        // ✅ Save student with password
        btnSave.addActionListener(e -> addStudent());

        // ✅ Back to dashboard
        btnBack.addActionListener(e -> {
            dispose();
            new AdminDashboard();
        });

        setVisible(true);
    }

    private void addStudent() {

        String name = tfName.getText();
        String roll = tfRoll.getText();
        String room = tfRoom.getText();
        String fees = cbFees.getSelectedItem().toString();
        String password = new String(tfPassword.getPassword());

        if (name.isEmpty() || roll.isEmpty() || room.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠ Please fill all fields");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students(name, roll, room, fees_status, password) VALUES (?, ?, ?, ?, ?)"
            );

            ps.setString(1, name);
            ps.setString(2, roll);
            ps.setString(3, room);
            ps.setString(4, fees);
            ps.setString(5, password);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "✅ Student Added Successfully!");

            dispose();
            new AdminDashboard();  // back to dashboard

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }
}
