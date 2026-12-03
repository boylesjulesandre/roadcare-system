package com.roadcare.app;

import com.roadcare.config.DatabaseConnection;
import java.awt.BorderLayout;
import java.awt.Font;
import java.sql.Connection;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class RoadCareApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(RoadCareApp::showWindow);
    }

    private static void showWindow() {
        JFrame frame = new JFrame("RoadCare - Vehicle Maintenance and Expense Monitoring");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(760, 420);
        frame.setLocationRelativeTo(null);

        JLabel heading = new JLabel("RoadCare", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        JLabel subtitle = new JLabel("Highway Vehicle Maintenance and Expense Monitoring System", SwingConstants.CENTER);
        JLabel status = new JLabel("Database connection has not been tested.", SwingConstants.CENTER);

        JButton testButton = new JButton("Test Database Connection");
        testButton.addActionListener(event -> {
            try (Connection connection = DatabaseConnection.getConnection()) {
                status.setText("Connected successfully to roadcare_db.");
                JOptionPane.showMessageDialog(frame, "Database connection successful.", "RoadCare", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                status.setText("Database connection failed. Check your local settings.");
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Database Connection Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.add(heading, BorderLayout.NORTH);
        center.add(subtitle, BorderLayout.CENTER);
        JPanel bottom = new JPanel(new BorderLayout(8, 8));
        bottom.add(status, BorderLayout.NORTH);
        bottom.add(testButton, BorderLayout.CENTER);
        center.add(bottom, BorderLayout.SOUTH);

        frame.add(center);
        frame.setVisible(true);
    }
}
