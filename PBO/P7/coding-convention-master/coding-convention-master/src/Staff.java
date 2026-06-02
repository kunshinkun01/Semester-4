/**
 * Class Staff merepresentasikan tenaga kependidikan.
 * Staff adalah subclass dari Person.
 *
 * Catatan: Seorang Staff dapat merangkap sebagai Lecturer.
 * Hal ini direpresentasikan dengan atribut lecturerRole bertipe Lecturer.
 * Ini adalah contoh type casting dan object composition dalam OOP.
 *
 * Class Diagram:
 * +----------------------------------+
 * |    Staff extends Person          |
 * +----------------------------------+
 * | - nip          : String          |
 * | - department   : String          |
 * | - position     : String          |
 * | - lecturerRole : Lecturer        |
 * +----------------------------------+
 * | + assignAsLecturer(Lecturer):void|
 * | + getLecturerRole() : Lecturer   |
 * | + isLecturer()      : boolean    |
 * | + displayInfo()     : void       |
 * +----------------------------------+
 */
public class Staff extends Person {

    private String nip;           // Nomor Induk Pegawai
    private String department;    // Departemen/Unit kerja
    private String position;      // Jabatan
    private Lecturer lecturerRole; // Peran sebagai dosen (opsional)

    /**
     * Constructor untuk membuat objek Staff.
     *
     * @param id         ID unik
     * @param name       Nama lengkap staff
     * @param email      Email staff
     * @param nip        Nomor Induk Pegawai
     * @param department Departemen tempat bekerja
     * @param position   Jabatan/posisi
     */
    public Staff(String id, String name, String email, String nip, String department, String position) {
        super(id, name, email);
        this.nip = nip;
        this.department = department;
        this.position = position;
        this.lecturerRole = null; // Belum tentu merangkap sebagai dosen
    }

    // ========================
    // Getter dan Setter
    // ========================

    public String getNip() {
        return nip;
    }

    public String getDepartment() {
        return department;
    }

    public String getPosition() {
        return position;
    }

    public Lecturer getLecturerRole() {
        return lecturerRole;
    }

    /**
     * Menetapkan staff sebagai dosen (merangkap jabatan).
     * Contoh penggunaan object reference dan type casting.
     *
     * @param lecturer Objek Lecturer yang menjadi peran tambahan staff ini
     */
    public void assignAsLecturer(Lecturer lecturer) {
        this.lecturerRole = lecturer;
        System.out.println(getName() + " kini juga berperan sebagai dosen.");
    }

    /**
     * Mengecek apakah staff ini juga berperan sebagai dosen.
     *
     * @return true jika merangkap sebagai dosen, false jika tidak
     */
    public boolean isLecturer() {
        return lecturerRole != null;
    }

    /**
     * Menampilkan informasi lengkap staff.
     * Override dari method displayInfo() milik Person.
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("NIP        : " + nip);
        System.out.println("Departemen : " + department);
        System.out.println("Jabatan    : " + position);
        if (isLecturer()) {
            System.out.println("Peran Dosen: Ya (NIDN: " + lecturerRole.getNidn() + ")");
        }
    }
}
