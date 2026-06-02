package com.stis.siakad.model;

public class Student {
    private String nim;
    private String name;
    private String gender;
    private String phoneNumber;
    private String major;
    private int entryYear;

    public Student(String nim, String name, String gender, String phoneNumber, String major, int entryYear) {
        this.nim = nim;
        this.name = name;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.major = major;
        this.entryYear = entryYear;
    }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public int getEntryYear() { return entryYear; }
    public void setEntryYear(int entryYear) { this.entryYear = entryYear; }

    @Override
    public String toString() {
        return "Mahasiswa [NIM=" + nim + ", Nama=" + name + ", Gender=" + gender + 
               ", Ponsel=" + phoneNumber + ", Jurusan=" + major + ", Tahun Masuk=" + entryYear + "]";
    }
}
