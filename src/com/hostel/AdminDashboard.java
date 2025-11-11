package com.hostel;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    JButton btnAddStudent, btnViewStudents, btnExitStudent,
            btnComplaints, btnViewHistory, btnLogout;


    public AdminDashboard() {

        setTitle("Admin Dashboard");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= LEFT SIDE MENU PANEL =================
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(8, 1, 0, 10));
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBackground(new Color(34, 40, 49));

        JLabel title = new JLabel("ADMIN PANEL", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        sidebar.add(title);

        btnAddStudent = menuButton("➕ Add Student");
        btnViewStudents = menuButton("📋 View Students");
        btnExitStudent = menuButton("🚪 Exit Student");
        btnComplaints = menuButton("⚠ Manage Complaints");
        btnViewHistory = menuButton("📁 Exit History");
        btnLogout = menuButton("🔙 Logout");

        sidebar.add(btnAddStudent);
        sidebar.add(btnViewStudents);
        sidebar.add(btnExitStudent);
        sidebar.add(btnComplaints);
        sidebar.add(btnViewHistory);
        sidebar.add(btnLogout);

        add(sidebar, BorderLayout.WEST);

        // ================= CENTER PANEL =================
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        add(contentPanel, BorderLayout.CENTER);

        // --------------- BUTTON ACTIONS --------------------

        btnAddStudent.addActionListener(e -> {
            dispose();
            new AddStudent();
        });

        btnViewStudents.addActionListener(e -> {
            dispose();
            new ViewStudents();
        });

        btnExitStudent.addActionListener(e -> {
            dispose();
            new ExitStudent();
        });



        btnComplaints.addActionListener(e -> {
            dispose();
            new ManageComplaints();
        });

        btnViewHistory.addActionListener(e -> {
            dispose();
            new ViewHistory();
        });

        btnLogout.addActionListener(e -> {
            dispose();
            new ChooseLogin();
        });

        setVisible(true);
    }

    // ✅ Modern Sidebar Button
    JButton menuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(57, 62, 70));
        btn.setBorderPainted(false);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(0, 173, 181)); // hover color
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(57, 62, 70)); // normal color
            }
        });
        return btn;
    }
}
