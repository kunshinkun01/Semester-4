package com.stis.oop.abs_intface;

import java.util.ArrayList;
import java.util.List;

public class Student extends CivitasAkademika implements IPembelajaran, IPenelitian {
    private List<Subject> subjects;
    private double ipk;

    public Student(String id, String nama, String email, String statusAktif, double ipk) {
        super(id, nama, email, statusAktif);
        this.subjects = new ArrayList<>();
        this.ipk = ipk;
    }

    public void enroll(Subject subject) {
        subjects.add(subject);
    }

    @Override
    public void tampilkanDashboard() {
        System.out.println("--- Dashboard Mahasiswa ---");
        System.out.println("Nama: " + nama);
        System.out.println("IPK: " + ipk);
        System.out.println("Jadwal hari ini: Statistika (08:00), Kalkulus (10:00)");
        System.out.println("Status UKT: Lunas");
    }

    @Override
    public void lihatMateri() {
        System.out.println("Mahasiswa " + nama + " melihat materi perkuliahan.");
    }

    @Override
    public void kerjakanTugas() {
        System.out.println("Mahasiswa " + nama + " sedang mengerjakan tugas.");
    }

    @Override
    public void lihatIPK() {
        System.out.println("IPK Mahasiswa " + nama + ": " + ipk);
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    @Override
    public void ajukanDanaPenelitian(String judul, double nominal) throws PenelitianException {
        throw new PenelitianException("Mahasiswa " + nama + " wajib menyertakan dosen pembimbing untuk mengajukan dana penelitian.");
    }

    @Override
    public void ajukanDanaPenelitian(String judul, double nominal, Lecturer pembimbing) throws PenelitianException {
        System.out.println("Mahasiswa " + nama + " mengajukan dana penelitian '" + judul + "' sebesar Rp" + nominal + " dengan pembimbing " + pembimbing.getNama());
    }
}
