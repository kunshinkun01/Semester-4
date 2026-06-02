/**
 * Class Student merepresentasikan mahasiswa.
 * Student adalah subclass dari Person.
 *
 * Class Diagram:
 * +---------------------------------+
 * |   Student extends Person        |
 * +---------------------------------+
 * | - nim          : String         |
 * | - major        : String         |
 * | - semester     : int            |
 * | - enrolledClasses : ClassRoom[] |
 * | - classCount   : int            |
 * +---------------------------------+
 * | + enrollClass(ClassRoom) : void |
 * | + displayInfo()          : void |
 * +---------------------------------+
 */
public class Student extends Person {

    private String nim;           // Nomor Induk Mahasiswa
    private String major;         // Program Studi
    private int semester;
    private ClassRoom[] enrolledClasses;  // Daftar kelas yang diikuti
    private int classCount;

    /**
     * Constructor untuk membuat objek Student.
     *
     * @param id       ID unik
     * @param name     Nama lengkap mahasiswa
     * @param email    Email mahasiswa
     * @param nim      Nomor Induk Mahasiswa
     * @param major    Program studi
     * @param semester Semester aktif
     */
    public Student(String id, String name, String email, String nim, String major, int semester) {
        super(id, name, email);  // Memanggil constructor superclass Person
        this.nim = nim;
        this.major = major;
        this.semester = semester;
        this.enrolledClasses = new ClassRoom[10]; // Maksimal ikut 10 kelas
        this.classCount = 0;
    }

    // ========================
    // Getter dan Setter
    // ========================

    public String getNim() {
        return nim;
    }

    public String getMajor() {
        return major;
    }

    public int getSemester() {
        return semester;
    }

    public ClassRoom[] getEnrolledClasses() {
        return enrolledClasses;
    }

    public int getClassCount() {
        return classCount;
    }

    /**
     * Mendaftarkan student ke sebuah kelas mata kuliah.
     * Student dapat mengikuti lebih dari 1 kelas.
     *
     * @param classRoom Kelas yang akan diikuti
     */
    public void enrollClass(ClassRoom classRoom) {
        if (classCount < enrolledClasses.length) {
            enrolledClasses[classCount] = classRoom;
            classCount++;
        } else {
            System.out.println("Batas maksimal kelas sudah tercapai untuk " + getName());
        }
    }

    /**
     * Menampilkan informasi lengkap student.
     * Override dari method displayInfo() milik Person.
     */
    @Override
    public void displayInfo() {
        super.displayInfo();  // Memanggil displayInfo() dari superclass
        System.out.println("NIM      : " + nim);
        System.out.println("Prodi    : " + major);
        System.out.println("Semester : " + semester);
    }
}
