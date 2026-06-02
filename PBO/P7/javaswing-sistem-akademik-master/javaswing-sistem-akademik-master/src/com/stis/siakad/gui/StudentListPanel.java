package com.stis.siakad.gui;

import com.stis.siakad.model.Student;
import com.stis.siakad.patterns.iterator.DaftarMahasiswa;
import com.stis.siakad.patterns.iterator.StudentIterator;
import com.stis.siakad.repository.MahasiswaRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentListPanel extends JPanel {
    private MahasiswaRepository repo;
    private JTable table;
    private DefaultTableModel tableModel;

    public StudentListPanel() {
        repo = new MahasiswaRepository();
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new String[]{"NIM", "Nama", "Gender", "Ponsel", "Jurusan", "Angkatan"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnAdd = new JButton("Tambah Mahasiswa");
        btnAdd.addActionListener(e -> {
            AddStudentDialog dialog = new AddStudentDialog((Frame) SwingUtilities.getWindowAncestor(this));
            dialog.setVisible(true);
            if (dialog.isSucceeded()) {
                refreshData();
            }
        });

        JPanel southPanel = new JPanel();
        southPanel.add(btnAdd);
        add(southPanel, BorderLayout.SOUTH);

        refreshData();
    }

    public void refreshData() {
        tableModel.setRowCount(0);
        List<Student> students = repo.findAll();
        
        // Menggunakan Iterator Pattern sesuai permintaan untuk tetap mempertahankan design pattern
        DaftarMahasiswa daftar = new DaftarMahasiswa();
        for (Student s : students) {
            daftar.addStudent(s);
        }

        StudentIterator iterator = daftar.getIterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            tableModel.addRow(new Object[]{
                s.getNim(), s.getName(), s.getGender(), s.getPhoneNumber(), s.getMajor(), s.getEntryYear()
            });
        }
    }
}
