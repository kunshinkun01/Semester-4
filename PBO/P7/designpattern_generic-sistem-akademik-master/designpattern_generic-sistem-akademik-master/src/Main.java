import model.Student;
import patterns.decorator.*;
import patterns.iterator.*;
import patterns.singleton.DatabaseConnection;
import patterns.strategy.*;
import repository.MahasiswaRepository;
import response.ApiResponse;
import util.DataExporter;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEM INFORMASI AKADEMIK (SIAKAD) DENGAN DESIGN PATTERNS & GENERICS ===\n");

        // 1. Singleton & Generic Interface
        System.out.println("--- 1. SINGLETON & GENERIC INTERFACE ---");
        MahasiswaRepository repo = new MahasiswaRepository();
        repo.save(new Student("2222001", "Budi Santoso"));
        repo.save(new Student("2222002", "Siti Aminah"));
        repo.save(new Student("2222003", "Iwan Fals"));
        System.out.println("Data mahasiswa telah disimpan via MahasiswaRepository yang mengimplementasikan IRepository<Student>.\n");

        // 2. Iterator & Generic Method
        System.out.println("--- 2. ITERATOR & GENERIC METHOD ---");
        List<Student> allStudents = repo.findAll();
        
        // Menggunakan Iterator untuk melihat satu per satu
        DaftarMahasiswa kelasOOP = new DaftarMahasiswa();
        for (Student s : allStudents) {
            kelasOOP.addStudent(s);
        }

        System.out.println("Dosen menggunakan StudentIterator untuk presensi:");
        StudentIterator iterator = kelasOOP.getIterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            System.out.println("Presensi: " + s.getName() + " (" + s.getNim() + ")");
        }
        System.out.println();

        // Menggunakan Generic Method untuk ekspor ke PDF
        DataExporter.exportToPDF(allStudents);

        // 3. Decorator & Generic Class
        System.out.println("--- 3. DECORATOR & GENERIC CLASS ---");
        ApiResponse<String> response = new ApiResponse<>("200", "Data Berhasil Disimpan", "Success");
        System.out.println("Sistem membungkus pesan ke dalam Generic ApiResponse:");
        System.out.println(response);

        System.out.println("\nMengirim notifikasi keberhasilan via Decorator:");
        Notification notification = new BasicNotification();
        notification = new EmailDecorator(notification);
        notification = new WADecorator(notification);
        notification.send(response.getMessage());
        System.out.println();

        // 4. Strategy Pattern
        System.out.println("--- 4. STRATEGY PATTERN ---");
        System.out.println("Mahasiswa membayar biaya administrasi cetak KHS:");
        TagihanUKT tagihanKHS = new TagihanUKT(50000);
        tagihanKHS.setPaymentMethod(new CreditCardPayment());
        tagihanKHS.bayar();

        System.out.println("\n=== SELESAI ===");
    }
}
