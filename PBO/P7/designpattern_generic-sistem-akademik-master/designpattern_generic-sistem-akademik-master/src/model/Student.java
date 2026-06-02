package model;

public class Student {
    private String nim;
    private String name;

    public Student(String nim, String name) {
        this.nim = nim;
        this.name = name;
    }

    public String getNim() { return nim; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return "Mahasiswa [NIM=" + nim + ", Nama=" + name + "]";
    }
}
