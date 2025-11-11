package com.hostel;

import javax.swing.*;
import java.awt.*;

public class ChooseLogin extends JFrame {

    public ChooseLogin() {
        setTitle("Hostel Management System");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // full screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== HEADER =====
        JLabel lblTitle = new JLabel("Select Login Type", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblTitle.setForeground(Color.WHITE);

        JPanel header = new JPanel();
        header.setBackground(new Color(0, 123, 255));
        header.setPreferredSize(new Dimension(0, 100));
        header.setLayout(new BorderLayout());
        header.add(lblTitle, BorderLayout.CENTER);

        // ===== CENTER PANEL =====
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 0, 30));
        centerPanel.setBackground(new Color(240, 240, 240));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(100, 400, 100, 400));

        JButton btnAdmin = createButton("Admin Login");
        JButton btnStudent = createButton("Student Login");
        JButton btnExit = createButton("Exit");

        centerPanel.add(btnAdmin);
        centerPanel.add(btnStudent);
        centerPanel.add(btnExit);

        add(header, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        // ====== BUTTON ACTIONS ======
        btnAdmin.addActionListener(e -> {
            dispose();
            new AdminLogin();
        });

        btnStudent.addActionListener(e -> {
            dispose();
            new StudentLogin();
        });

        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 28));
        btn.setBackground(new Color(41, 128, 185));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(30, 144, 255));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(41, 128, 185));
            }
        });
        return btn;
    }
}
