/**
 * Class Subject merepresentasikan sebuah mata kuliah.
 *
 * Class Diagram:
 * +------------------------------+
 * |           Subject            |
 * +------------------------------+
 * | - subjectCode   : String     |
 * | - subjectName   : String     |
 * | - theoryCredits : int        |
 * | - labCredits    : int        |
 * +------------------------------+
 * | + getTotalCredits()  : int   |
 * | + getTotalLabCredits(): int  |
 * | + displayInfo()      : void  |
 * +------------------------------+
 */
public class Subject {

    private String subjectCode;
    private String subjectName;
    private int theoryCredits;  // SKS Teori
    private int labCredits;     // SKS Praktikum

    /**
     * Constructor untuk membuat objek Subject (Mata Kuliah).
     *
     * @param subjectCode   Kode mata kuliah
     * @param subjectName   Nama mata kuliah
     * @param theoryCredits Jumlah SKS teori
     * @param labCredits    Jumlah SKS praktikum
     */
    public Subject(String subjectCode, String subjectName, int theoryCredits, int labCredits) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.theoryCredits = theoryCredits;
        this.labCredits = labCredits;
    }

    // ========================
    // Getter dan Setter
    // ========================

    public String getSubjectCode() {
        return subjectCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getTheoryCredits() {
        return theoryCredits;
    }

    public int getLabCredits() {
        return labCredits;
    }

    /**
     * Menghitung total SKS (teori + praktikum).
     *
     * @return total SKS
     */
    public int getTotalCredits() {
        return theoryCredits + labCredits;
    }

    /**
     * Mengembalikan jumlah SKS praktikum.
     *
     * @return SKS praktikum
     */
    public int getTotalLabCredits() {
        return labCredits;
    }

    /**
     * Menampilkan informasi mata kuliah.
     */
    public void displayInfo() {
        System.out.println("Kode MK     : " + subjectCode);
        System.out.println("Nama MK     : " + subjectName);
        System.out.println("SKS Teori   : " + theoryCredits);
        System.out.println("SKS Praktikum: " + labCredits);
        System.out.println("Total SKS   : " + getTotalCredits());
    }
}
