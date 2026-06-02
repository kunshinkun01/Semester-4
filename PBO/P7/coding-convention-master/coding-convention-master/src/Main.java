/**
 * Class Main - Entry point aplikasi Sistem Akademik Kampus.
 *
 * Materi OOP Pertemuan 3:
 * 1. Object dan Class di Java
 * 2. Implementasi Class Diagram menjadi deklarasi class
 * 3. Coding Convention
 * 4. Instansiasi object dan constructor
 * 5. Object scope
 * 6. Type casting
 */
public class Main {

    public static void main(String[] args) {

        // ============================================================
        // 1. INSTANSIASI OBJECT - Membuat objek dari masing-masing class
        // ============================================================

        // Membuat objek Subject (Mata Kuliah)
        Subject statistika = new Subject("MAT301", "Statistika", 2, 1);
        Subject kalkulus   = new Subject("MAT101", "Kalkulus", 3, 0);

        // Membuat objek Lecturer (Dosen)
        Lecturer wahyu = new Lecturer("D001", "Wahyu", "wahyu@kampus.ac.id", "1234567890", "Statistika");
        Lecturer adi   = new Lecturer("D002", "Adi", "adi@kampus.ac.id", "0987654321", "Matematika");

        // Membuat objek Student (Mahasiswa)
        Student astri = new Student("M001", "Astri", "astri@student.ac.id", "2021001", "Teknik Informatika", 4);
        Student alya  = new Student("M002", "Alya",  "alya@student.ac.id",  "2021002", "Teknik Informatika", 4);
        Student dina  = new Student("M003", "Dina",  "dina@student.ac.id",  "2021003", "Teknik Informatika", 4);

        // Membuat objek Staff (Tenaga Kependidikan)
        // Contoh: Budi adalah staff yang juga merangkap sebagai dosen
        Staff budi = new Staff("S001", "Budi", "budi@kampus.ac.id", "NIP001", "Akademik", "Staf Pengajar");

        // ============================================================
        // 2. OBJECT SCOPE - Membuat ClassRoom dan menghubungkan objek
        // ============================================================

        // Membuat kelas Statistika yang diajar oleh Wahyu
        ClassRoom kelasStatistika = new ClassRoom("STAT-A", statistika, wahyu);
        kelasStatistika.addStudent(astri);
        kelasStatistika.addStudent(alya);

        // Mendaftarkan kelas ke lecturer dan student (relasi dua arah)
        wahyu.teachClass(kelasStatistika);
        astri.enrollClass(kelasStatistika);
        alya.enrollClass(kelasStatistika);

        // Membuat kelas Kalkulus yang diajar oleh Adi
        ClassRoom kelasKalkulus = new ClassRoom("KALK-A", kalkulus, adi);
        kelasKalkulus.addStudent(dina);

        adi.teachClass(kelasKalkulus);
        dina.enrollClass(kelasKalkulus);

        // ============================================================
        // 3. TYPE CASTING - Staff merangkap sebagai Lecturer
        // ============================================================

        // Budi (Staff) juga berperan sebagai dosen
        // Kita buat objek Lecturer untuk peran tersebut
        Lecturer budiSebagaiDosen = new Lecturer("D003", "Budi", "budi@kampus.ac.id", "1122334455", "Umum");
        budi.assignAsLecturer(budiSebagaiDosen);

        // Type casting: memperlakukan Staff sebagai Person (upcasting)
        Person seseorang = budi; // upcasting - otomatis
        System.out.println("Nama (via Person reference): " + seseorang.getName());

        // Downcasting: mengembalikan ke tipe Staff
        Staff staffKembali = (Staff) seseorang; // downcasting - eksplisit
        System.out.println("Jabatan: " + staffKembali.getPosition());

        // ============================================================
        // 4. OUTPUT UTAMA
        // ============================================================

        System.out.println();
        System.out.println("=== OUTPUT UTAMA ===");
        System.out.println();

        // Output 1: Wahyu mengajar Statistika dan diikuti oleh 2 siswa
        String namaLecturer  = wahyu.getName();
        String namaMataKuliah = kelasStatistika.getSubject().getSubjectName();
        int jumlahSiswa      = kelasStatistika.getStudentCount();
        String namaSiswa1    = kelasStatistika.getStudents()[0].getName();
        String namaSiswa2    = kelasStatistika.getStudents()[1].getName();

        System.out.println(namaLecturer + " mengajar " + namaMataKuliah +
                " dan diikuti oleh " + jumlahSiswa + " siswa yaitu " +
                namaSiswa1 + " dan " + namaSiswa2);

        // Output 2: Student bernama Dina mengikuti kelas Kalkulus yang diajar oleh Adi
        String namaDina        = dina.getName();
        String namaKelasDina   = kelasKalkulus.getSubject().getSubjectName();
        String namaDosenDina   = kelasKalkulus.getLecturer().getName();

        System.out.println("student bernama " + namaDina + " mengikuti kelas " +
                namaKelasDina + " yang diajar oleh " + namaDosenDina);

        // ============================================================
        // 5. INFORMASI TAMBAHAN - displayInfo() dari masing-masing class
        // ============================================================

        System.out.println();
        System.out.println("=== INFO MATA KULIAH ===");
        statistika.displayInfo();
        System.out.println();
        kalkulus.displayInfo();

        System.out.println();
        System.out.println("=== INFO KELAS ===");
        kelasStatistika.displayInfo();
        System.out.println();
        kelasKalkulus.displayInfo();

        System.out.println();
        System.out.println("=== INFO STAFF ===");
        budi.displayInfo();
    }
}
