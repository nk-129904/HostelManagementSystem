package com.hostel;

import javax.swing.*;
import java.awt.*;

public class StudentDashboard extends JFrame {

    JButton btnPersonal, btnComplaint, btnLogout;
    String roll, name, room, fees;

    public StudentDashboard(String roll, String name, String room, String fees) {

        this.roll = roll;
        this.name = name;
        this.room = room;
        this.fees = fees;

        setTitle("Student Dashboard");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));

        btnPersonal = new JButton("View Personal Details");
        btnComplaint = new JButton("Submit Complaint");
        btnLogout = new JButton("Logout");

        add(btnPersonal);
        add(btnComplaint);
        add(btnLogout);

        btnPersonal.addActionListener(e -> showPersonalDetails());
        btnComplaint.addActionListener(e -> new StudentComplaint(roll));
        btnLogout.addActionListener(e -> {
            dispose();
            new ChooseLogin();
        });

        setVisible(true);
    }

    // ✅ Personal details popup
    private void showPersonalDetails() {
        JOptionPane.showMessageDialog(this,
                "Name: " + name + "\n" +
                "Roll No: " + roll + "\n" +
                "Room No: " + room + "\n" +
                "Fees Status: " + fees,
                "Personal Details",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
