package com.stis.siakad.gui;

import com.stis.siakad.model.Student;
import com.stis.siakad.patterns.decorator.BasicNotification;
import com.stis.siakad.patterns.decorator.Notification;
import com.stis.siakad.patterns.decorator.WADecorator;
import com.stis.siakad.repository.MahasiswaRepository;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddStudentDialog extends JDialog {
    private JTextField tfNim, tfNama, tfPonsel, tfJurusan, tfTahun;
    private JComboBox<String> cbGender;
    private MahasiswaRepository repo;
    private boolean succeeded;
    private Notification notification;

    public AddStudentDialog(Frame parent) {
        super(parent, "Tambah Mahasiswa", true);
        repo = new MahasiswaRepository();
        notification = new WADecorator(new BasicNotification());

        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("NIM:"));
        tfNim = new JTextField();
        panel.add(tfNim);

        panel.add(new JLabel("Nama:"));
        tfNama = new JTextField();
        panel.add(tfNama);

        panel.add(new JLabel("Gender:"));
        cbGender = new JComboBox<>(new String[]{"Laki-laki", "Perempuan"});
        panel.add(cbGender);

        panel.add(new JLabel("No. Ponsel:"));
        tfPonsel = new JTextField();
        panel.add(tfPonsel);

        panel.add(new JLabel("Jurusan:"));
        tfJurusan = new JTextField();
        panel.add(tfJurusan);

        panel.add(new JLabel("Tahun Masuk:"));
        tfTahun = new JTextField();
        panel.add(tfTahun);

        JButton btnSave = new JButton("Simpan");
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Student s = new Student(
                        tfNim.getText(),
                        tfNama.getText(),
                        cbGender.getSelectedItem().toString(),
                        tfPonsel.getText(),
                        tfJurusan.getText(),
                        Integer.parseInt(tfTahun.getText())
                    );
                    repo.save(s);
                    notification.send("Berhasil menambah " + s.getName());
                    succeeded = true;
                    dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(AddStudentDialog.this, "Error: " + ex.getMessage());
                }
            }
        });

        JButton btnCancel = new JButton("Batal");
        btnCancel.addActionListener(e -> dispose());

        panel.add(btnSave);
        panel.add(btnCancel);

        add(panel);
        pack();
        setLocationRelativeTo(parent);
    }

    public boolean isSucceeded() {
        return succeeded;
    }
}
