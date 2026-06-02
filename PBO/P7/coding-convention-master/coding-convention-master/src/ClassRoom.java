/**
 * Class ClassRoom merepresentasikan sebuah kelas mata kuliah
 * yang mempertemukan Lecturer dengan Student.
 *
 * Class Diagram:
 * +----------------------------------+
 * |           ClassRoom              |
 * +----------------------------------+
 * | - classCode  : String            |
 * | - subject    : Subject           |
 * | - lecturer   : Lecturer          |
 * | - students   : Student[]         |
 * | - studentCount : int             |
 * +----------------------------------+
 * | + addStudent(Student)   : void   |
 * | + displayInfo()         : void   |
 * +----------------------------------+
 */
public class ClassRoom {

    private String classCode;
    private Subject subject;
    private Lecturer lecturer;
    private Student[] students;
    private int studentCount;

    /**
     * Constructor untuk membuat objek ClassRoom.
     *
     * @param classCode Kode kelas
     * @param subject   Mata kuliah yang diajarkan
     * @param lecturer  Dosen pengajar kelas ini
     */
    public ClassRoom(String classCode, Subject subject, Lecturer lecturer) {
        this.classCode = classCode;
        this.subject = subject;
        this.lecturer = lecturer;
        this.students = new Student[50]; // Kapasitas maksimal 50 mahasiswa
        this.studentCount = 0;
    }

    // ========================
    // Getter
    // ========================

    public String getClassCode() {
        return classCode;
    }

    public Subject getSubject() {
        return subject;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public Student[] getStudents() {
        return students;
    }

    public int getStudentCount() {
        return studentCount;
    }

    /**
     * Menambahkan mahasiswa ke dalam kelas ini.
     *
     * @param student Mahasiswa yang akan ditambahkan
     */
    public void addStudent(Student student) {
        if (studentCount < students.length) {
            students[studentCount] = student;
            studentCount++;
        } else {
            System.out.println("Kelas " + classCode + " sudah penuh!");
        }
    }

    /**
     * Menampilkan informasi kelas beserta daftar mahasiswa.
     */
    public void displayInfo() {
        System.out.println("Kode Kelas  : " + classCode);
        System.out.println("Mata Kuliah : " + subject.getSubjectName());
        System.out.println("Dosen       : " + lecturer.getName());
        System.out.println("Jumlah Mhs  : " + studentCount);
        if (studentCount > 0) {
            System.out.println("Daftar Mahasiswa:");
            for (int i = 0; i < studentCount; i++) {
                System.out.println("  " + (i + 1) + ". " + students[i].getName());
            }
        }
    }
}
