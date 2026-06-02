package com.stis.siakad;

import com.stis.siakad.gui.LoginDialog;
import com.stis.siakad.gui.MainFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Menggunakan SwingUtilities.invokeLater untuk menjalankan GUI di Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            try {
                // Set Look and Feel sistem agar tampilan menyesuaikan OS
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Tampilkan Dialog Login Terlebih Dahulu
            LoginDialog loginDlg = new LoginDialog(null);
            loginDlg.setVisible(true);

            // Jika login berhasil, tampilkan MainFrame
            if (loginDlg.isSucceeded()) {
                MainFrame mainFrame = new MainFrame(loginDlg.getLoggedUser());
                mainFrame.setVisible(true);
            } else {
                System.out.println("Login dibatalkan atau gagal. Aplikasi ditutup.");
                System.exit(0);
            }
        });
    }
}
