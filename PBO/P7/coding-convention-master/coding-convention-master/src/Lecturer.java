/**
 * Class Lecturer merepresentasikan dosen pengajar.
 * Lecturer adalah subclass dari Person.
 *
 * Class Diagram:
 * +----------------------------------+
 * |   Lecturer extends Person        |
 * +----------------------------------+
 * | - nidn         : String          |
 * | - specialization : String        |
 * | - taughtClasses : ClassRoom[]    |
 * | - classCount   : int             |
 * +----------------------------------+
 * | + teachClass(ClassRoom) : void   |
 * | + displayInfo()         : void   |
 * +----------------------------------+
 */
public class Lecturer extends Person {

    private String nidn;              // Nomor Induk Dosen Nasional
    private String specialization;   // Bidang keahlian
    private ClassRoom[] taughtClasses; // Daftar kelas yang diajar
    private int classCount;

    /**
     * Constructor untuk membuat objek Lecturer.
     *
     * @param id             ID unik
     * @param name           Nama lengkap dosen
     * @param email          Email dosen
     * @param nidn           Nomor Induk Dosen Nasional
     * @param specialization Bidang keahlian/spesialisasi
     */
    public Lecturer(String id, String name, String email, String nidn, String specialization) {
        super(id, name, email);
        this.nidn = nidn;
        this.specialization = specialization;
        this.taughtClasses = new ClassRoom[10]; // Maksimal mengajar 10 kelas
        this.classCount = 0;
    }

    // ========================
    // Getter dan Setter
    // ========================

    public String getNidn() {
        return nidn;
    }

    public String getSpecialization() {
        return specialization;
    }

    public ClassRoom[] getTaughtClasses() {
        return taughtClasses;
    }

    public int getClassCount() {
        return classCount;
    }

    /**
     * Menambahkan kelas yang diajar oleh lecturer.
     * Seorang lecturer dapat mengajar lebih dari 1 kelas.
     *
     * @param classRoom Kelas yang akan diajar
     */
    public void teachClass(ClassRoom classRoom) {
        if (classCount < taughtClasses.length) {
            taughtClasses[classCount] = classRoom;
            classCount++;
        } else {
            System.out.println("Batas maksimal kelas sudah tercapai untuk dosen " + getName());
        }
    }

    /**
     * Menampilkan informasi lengkap lecturer.
     * Override dari method displayInfo() milik Person.
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("NIDN         : " + nidn);
        System.out.println("Spesialisasi : " + specialization);
    }
}
