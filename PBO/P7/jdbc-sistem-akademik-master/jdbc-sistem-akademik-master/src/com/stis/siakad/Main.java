package com.stis.siakad;
import com.stis.siakad.model.Student;
import com.stis.siakad.model.Payment;
import com.stis.siakad.patterns.decorator.*;
import com.stis.siakad.patterns.iterator.*;
import com.stis.siakad.patterns.strategy.*;
import com.stis.siakad.repository.MahasiswaRepository;
import com.stis.siakad.repository.PaymentRepository;
import com.stis.siakad.response.ApiResponse;
import com.stis.siakad.util.DataExporter;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEM INFORMASI AKADEMIK (SIAKAD) BERBASIS JDBC & DESIGN PATTERNS ===\n");

        MahasiswaRepository repo = new MahasiswaRepository();
        Notification notification = new BasicNotification();
        //notification = new EmailDecorator(notification);
        notification = new WADecorator(notification);

        // 1. CREATE DATA MAHASISWA
        System.out.println("--- 1. CREATE DATA MAHASISWA ---");
        Student mhs1 = new Student("2222003", "Elma Savira", "Perempuan", "081234567099", "Komputasi", 2022);
        repo.save(mhs1);
        notification.send("Data mahasiswa " + mhs1.getName() + " berhasil ditambahkan.");
        System.out.println();

        // 2. UPDATE DATA MAHASISWA
        System.out.println("--- 2. UPDATE DATA MAHASISWA ---");
        mhs1.setName("Elma Savira Cahyono (Updated)");
        mhs1.setMajor("Sains Data");
        repo.update(mhs1);
        notification.send("Data mahasiswa " + mhs1.getNim() + " berhasil diperbarui.");
        System.out.println();

        // 3. READ DATA MAHASISWA (ITERATOR)
        System.out.println("--- 3. DAFTAR MAHASISWA (ITERATOR) ---");
        List<Student> allStudents = repo.findAll();
        DaftarMahasiswa kelas = new DaftarMahasiswa();
        for (Student s : allStudents) {
            kelas.addStudent(s);
        }
        StudentIterator iterator = kelas.getIterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println();

        // 4. PEMBAYARAN UKT (STRATEGY PATTERN)
        System.out.println("--- 4. PEMBAYARAN UKT ---");
        TagihanUKT tagihan = new TagihanUKT(5000000);
        tagihan.setPaymentMethod(new BankTransferPayment());
        tagihan.bayar("2222003");
        notification.send("Pembayaran UKT untuk NIM 2222001 berhasil dilakukan.");
        
        // Simulasi Ekspor Bukti Bayar
        PaymentRepository payRepo = new PaymentRepository();
        List<Payment> allPayments = payRepo.findAll();
        DataExporter.exportToPDF(allPayments);
        System.out.println();

        // 5. HAPUS DATA PEMBAYARAN & MAHASISWA
        /* System.out.println("--- 5. HAPUS DATA ---");
        if (!allPayments.isEmpty()) {
            String lastPayId = allPayments.get(allPayments.size() - 1).getId();
            tagihan.hapusPembayaran(lastPayId);
            notification.send("Data pembayaran " + lastPayId + " berhasil dihapus.");
        }

        repo.delete("2222001");
        notification.send("Data mahasiswa 2222001 berhasil dihapus.");*/

        System.out.println("\n=== PRAKTIKUM SELESAI ===");
    }
}
