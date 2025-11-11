package com.hostel;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AdminLogin extends JFrame {

    JTextField tfUser;
    JPasswordField tfPass;

    public AdminLogin() {

        setTitle("Admin Login");
        setSize(380, 330);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Admin Login");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 15));
        formPanel.setOpaque(false);

        JLabel lblUser = new JLabel("👤 Username:");
        JLabel lblPass = new JLabel("🔒 Password:");

        tfUser = new JTextField();
        tfUser.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        tfPass = new JPasswordField();
        tfPass.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        formPanel.add(lblUser);
        formPanel.add(tfUser);
        formPanel.add(lblPass);
        formPanel.add(tfPass);

        JButton btnLogin = new JButton("Login ▶");
        JButton btnBack = new JButton("⬅ Back");

        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnLogin.setBackground(new Color(51, 153, 255));
        btnLogin.setForeground(Color.WHITE);

        btnBack.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 15, 10));
        btnPanel.add(btnBack);
        btnPanel.add(btnLogin);

        main.add(title);
        main.add(formPanel);
        main.add(Box.createVerticalStrut(20));
        main.add(btnPanel);

        add(main);

        // ✅ Login Click
        btnLogin.addActionListener(e -> validateAdmin());

        // ✅ Back Click
        btnBack.addActionListener(e -> {
            dispose();
            new ChooseLogin();
        });

        setVisible(true);
    }

    private void validateAdmin() {
        String user = tfUser.getText();
        String pass = new String(tfPass.getPassword());

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT * FROM admin WHERE username=? AND password=?"
             )) {

            ps.setString(1, user);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "✅ Login Successful!");
                dispose();
                new AdminDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Invalid Username or Password");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }
}
