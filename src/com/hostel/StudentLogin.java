package com.hostel;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentLogin extends JFrame {

    JTextField tfRoll;
    JPasswordField tfPass;
    JButton btnLogin, btnBack;

    public StudentLogin() {

        setTitle("Student Login");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));

        JLabel lblRoll = new JLabel("Roll No:");
        JLabel lblPass = new JLabel("Password:");

        tfRoll = new JTextField();
        tfPass = new JPasswordField();

        btnLogin = new JButton("Login");
        btnBack = new JButton("Back");

        add(lblRoll); add(tfRoll);
        add(lblPass); add(tfPass);
        add(btnBack); add(btnLogin);

        btnLogin.addActionListener(e -> validateStudentLogin());
        btnBack.addActionListener(e -> {
            dispose();
            new ChooseLogin();
        });

        setVisible(true);
    }

    private void validateStudentLogin() {

        String roll = tfRoll.getText();
        String pass = new String(tfPass.getPassword());

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT name, room, fees_status FROM students WHERE roll=? AND password=?"
             )) {

            ps.setString(1, roll);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                String room = rs.getString("room");
                String fees = rs.getString("fees_status");

                dispose();
                new StudentDashboard(roll, name, room, fees); // ✅ student dashboard

            } else {
                JOptionPane.showMessageDialog(this, "❌ Invalid Roll Number / Password!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
