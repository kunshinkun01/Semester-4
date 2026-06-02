package com.stis.siakad.gui;

import com.stis.siakad.model.User;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private User currentUser;
    private DashboardPanel dashboardPanel;
    private StudentListPanel studentListPanel;
    private JTabbedPane tabbedPane;

    public MainFrame(User user) {
        this.currentUser = user;
        setTitle("SIAKAD - Sistem Informasi Akademik (Admin: " + user.getUsername() + ")");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();
        
        dashboardPanel = new DashboardPanel();
        studentListPanel = new StudentListPanel();

        tabbedPane.addTab("Beranda", dashboardPanel);
        tabbedPane.addTab("Manajemen Mahasiswa", studentListPanel);

        // Update dashboard saat tab berpindah
        tabbedPane.addChangeListener(e -> {
            if (tabbedPane.getSelectedIndex() == 0) {
                dashboardPanel.refreshData();
            }
        });

        add(tabbedPane);
    }
}
