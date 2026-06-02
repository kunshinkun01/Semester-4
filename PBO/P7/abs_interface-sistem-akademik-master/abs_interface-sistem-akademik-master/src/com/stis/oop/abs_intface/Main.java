package com.stis.oop.abs_intface;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        try {
            // Mata Kuliah
            Subject statistika = new Subject("Statistika", 2, 1);
            Subject kalkulus = new Subject("Kalkulus", 3, 0);

            // Dosen: Wahyu
            Lecturer wahyu = new Lecturer("L001", "Wahyu", "wahyu@stis.ac.id", "Aktif", "NIDN001");

            // Mahasiswa: Astri, Alya, Dina
            Student astri = new Student("S001", "Astri", "astri@stis.ac.id", "Aktif", 3.8);
            Student alya = new Student("S002", "Alya", "alya@stis.ac.id", "Aktif", 3.7);
            Student dina = new Student("S003", "Dina", "dina@stis.ac.id", "Aktif", 3.9);

            // Staf Keuangan: Budi
            Staff budi = new Staff("ST002", "Budi", "budi@stis.ac.id", "Aktif", "Bagian Keuangan");

            // Staf yang juga mengajar (Asisten Ahli): Adi
            StaffLecturer adi = new StaffLecturer("ST001", "Adi", "adi@stis.ac.id", "Aktif", "IT Support");

            System.out.println("=== Demonstrasi Sistem Informasi Akademik ===\n");

            // 1. Login & Dashboard
            wahyu.login("wahyu@stis.ac.id", "password123");
            wahyu.tampilkanDashboard();
            System.out.println();

            astri.login("astri@stis.ac.id", "passStudent");
            astri.tampilkanDashboard();
            System.out.println();

            budi.tampilkanDashboard();
            System.out.println();

            // 2. Manajemen Nilai (Dosen)
            wahyu.inputNilai(statistika, astri, 85.0);
            wahyu.validasiKRS();
            System.out.println();

            // 3. Pembelajaran (Mahasiswa)
            dina.lihatMateri();
            dina.lihatIPK();
            System.out.println();

            // 4. Manajemen Keuangan (Staf)
            budi.buatTagihan(astri);
            budi.konfirmasiPembayaran();
            System.out.println();

            // 5. Output spesifik sesuai permintaan sebelumnya
            // "Wahyu mengajar Statistika dan diikuti oleh 2 siswa yaitu Astri dan Alya"
            wahyu.teach(statistika, Arrays.asList(astri, alya));

            // "student bernama Dina mengikuti kelas Kalkulus yang diajar oleh Adi"
            adi.teach(kalkulus, Arrays.asList(dina));
            System.out.println();

            // 6. Penelitian (Fitur Baru dengan Exception)
            System.out.println("=== Fitur Pengajuan Dana Penelitian ===");
            try {
                // Mahasiswa mencoba mengajukan tanpa pembimbing
                astri.ajukanDanaPenelitian("Analisis Sentimen Twitter", 5000000);
            } catch (PenelitianException e) {
                System.out.println("Gagal Mengajukan: " + e.getMessage());
            }

            try {
                // Mahasiswa mengajukan dengan pembimbing
                astri.ajukanDanaPenelitian("Analisis Sentimen Twitter", 5000000, wahyu);
                // Dosen mengajukan dana penelitian yang berhasil
                wahyu.ajukanDanaPenelitian("Pengembangan AI untuk Pendidikan", 25000000);
                
                // Dosen gagal mengajukan dana penelitian karena nominal terlalu besar
                System.out.println("\n--- Contoh Dosen Gagal Mengajukan Dana ---");
                wahyu.ajukanDanaPenelitian("Proyek Riset Super Besar", 100000000);
            } catch (PenelitianException e) {
                System.out.println("Gagal Mengajukan: " + e.getMessage());
            }
            System.out.println();
            // 7. Pembayaran Semester
            System.out.println("=== Fitur Pembayaran Semester ===");
            SemesterPayment bayarAstri = new SemesterPayment(astri);
            SemesterPayment bayarAlya = new SemesterPayment(alya);
            SemesterPayment bayarDina = new SemesterPayment(dina);

            // 5 Contoh Pembayaran Sukses
            try {
                bayarAstri.pay(8000000, "Bank Transfer"); // Sukses 1
                bayarAlya.pay(7500000, "QRIS");          // Sukses 2
                bayarDina.pay(6000000, "Autodebit");     // Sukses 3
                bayarAstri.pay(12000000, "QRIS");         // Sukses 4
                bayarAlya.pay(15000000, "Bank Transfer"); // Sukses 5
            } catch (PaymentException e) {
                System.out.println(e.getMessage());
            }

            System.out.println("\n--- Contoh Pembayaran Gagal ---");
            // 2 Contoh Pembayaran Gagal
            try {
                // Kurang dari minimal (6 juta)
                System.out.println("Skenario 1: Nominal kurang dari Rp6.000.000");
                bayarDina.pay(5000000, "QRIS");
            } catch (PaymentException e) {
                System.out.println(e.getMessage());
            }

            try {
                // Lebih dari maksimal (15 juta)
                System.out.println("\nSkenario 2: Nominal lebih dari Rp15.000.000");
                bayarAlya.pay(20000000, "Bank Transfer");
            } catch (PaymentException e) {
                System.out.println(e.getMessage());
            }
            System.out.println();

            // 8. Logout
            wahyu.logout();

        } catch (InvalidSksException e) {
            System.err.println("Error SKS: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}
