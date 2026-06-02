/**
 * Superclass yang merepresentasikan seseorang (Person) secara umum.
 * Class ini menjadi dasar (parent) dari class Lecturer, Student, dan Staff.
 *
 * Class Diagram:
 * +-----------------------+
 * |        Person         |
 * +-----------------------+
 * | - id     : String     |
 * | - name   : String     |
 * | - email  : String     |
 * +-----------------------+
 * | + getId()   : String  |
 * | + getName() : String  |
 * | + getEmail(): String  |
 * | + displayInfo() : void|
 * +-----------------------+
 */
public class Person {

    // Atribut umum yang dimiliki semua orang
    private String id;
    private String name;
    private String email;

    /**
     * Constructor untuk membuat objek Person.
     *
     * @param id    Nomor identitas unik
     * @param name  Nama lengkap
     * @param email Alamat email
     */
    public Person(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // ========================
    // Getter dan Setter
    // ========================

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Menampilkan informasi dasar dari Person.
     * Method ini dapat di-override oleh subclass.
     */
    public void displayInfo() {
        System.out.println("ID   : " + id);
        System.out.println("Nama : " + name);
        System.out.println("Email: " + email);
    }
}
