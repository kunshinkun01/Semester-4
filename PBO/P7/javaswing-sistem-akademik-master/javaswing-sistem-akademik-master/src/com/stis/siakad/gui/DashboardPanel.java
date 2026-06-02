package com.stis.siakad.gui;

import com.stis.siakad.repository.MahasiswaRepository;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class DashboardPanel extends JPanel {
    private MahasiswaRepository repo;
    private JLabel lblTotal;
    private JTextArea txtGender;
    private JTextArea txtMajor;

    public DashboardPanel() {
        repo = new MahasiswaRepository();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Statistik Data Mahasiswa", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        JPanel statsPanel = new JPanel(new GridLayout(3, 1, 10, 10));

        lblTotal = new JLabel("Total Mahasiswa: 0");
        lblTotal.setFont(new Font("Arial", Font.PLAIN, 14));
        statsPanel.add(lblTotal);

        txtGender = new JTextArea(5, 20);
        txtGender.setEditable(false);
        txtGender.setBackground(getBackground());
        statsPanel.add(new JScrollPane(txtGender));

        txtMajor = new JTextArea(5, 20);
        txtMajor.setEditable(false);
        txtMajor.setBackground(getBackground());
        statsPanel.add(new JScrollPane(txtMajor));

        add(statsPanel, BorderLayout.CENTER);
        
        refreshData();
    }

    public void refreshData() {
        int total = repo.getTotalStudents();
        lblTotal.setText("Total Mahasiswa: " + total);

        Map<String, Integer> genderMap = repo.getCountByGender();
        StringBuilder sbGender = new StringBuilder("Berdasarkan Gender:\n");
        for (Map.Entry<String, Integer> entry : genderMap.entrySet()) {
            sbGender.append("- ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        txtGender.setText(sbGender.toString());

        Map<String, Integer> majorMap = repo.getCountByMajor();
        StringBuilder sbMajor = new StringBuilder("Berdasarkan Jurusan:\n");
        for (Map.Entry<String, Integer> entry : majorMap.entrySet()) {
            sbMajor.append("- ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        txtMajor.setText(sbMajor.toString());
    }
}
