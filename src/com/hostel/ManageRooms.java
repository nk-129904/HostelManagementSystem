package com.hostel;

import javax.swing.*;
import java.awt.*;

public class ManageRooms extends JFrame {

    public ManageRooms() {
        setTitle("Manage Rooms");
        setSize(500, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel info = new JLabel("TODO: Manage room capacity / add rooms", SwingConstants.CENTER);
        info.setFont(new Font("Arial", Font.PLAIN, 16));

        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(e -> {
            dispose();
            new AdminDashboard();
        });

        add(info, BorderLayout.CENTER);
        add(btnBack, BorderLayout.SOUTH);
        setVisible(true);
    }
}
