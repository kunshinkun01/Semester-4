package com.stis.oop.abs_intface;

import java.util.List;

public class Lecturer extends CivitasAkademika implements IManajemenNilai, Teaching, IPenelitian {
    private String nidn;

    public Lecturer(String id, String nama, String email, String statusAktif, String nidn) {
        super(id, nama, email, statusAktif);
        this.nidn = nidn;
    }

    @Override
    public void tampilkanDashboard() {
        System.out.println("--- Dashboard Dosen ---");
        System.out.println("Nama: " + nama);
        System.out.println("NIDN: " + nidn);
        System.out.println("Jadwal: Mengajar Statistika, Bimbingan Mahasiswa: 10 orang.");
    }

    @Override
    public void inputNilai(Subject mk, Student m, double nilai) {
        System.out.println("Dosen " + nama + " menginput nilai " + nilai + " untuk mahasiswa " + m.getNama() + " pada mata kuliah " + mk.getName());
    }

    @Override
    public void validasiKRS() {
        System.out.println("Dosen " + nama + " memvalidasi KRS mahasiswa.");
    }

    @Override
    public void teach(Subject subject, List<Student> students) {
        StringBuilder studentNames = new StringBuilder();
        for (int i = 0; i < students.size(); i++) {
            studentNames.append(students.get(i).getNama());
            if (i < students.size() - 1) {
                studentNames.append(" dan ");
            }
        }
        System.out.println(nama + " mengajar " + subject.getName() + " dan diikuti oleh " + students.size() + " siswa yaitu " + studentNames.toString());
    }

    @Override
    public void ajukanDanaPenelitian(String judul, double nominal) throws PenelitianException {
        if (nominal > 50000000) {
            throw new PenelitianException("Dana penelitian mandiri untuk Dosen " + nama + " tidak boleh melebihi Rp50.000.000");
        }
        System.out.println("Dosen " + nama + " mengajukan dana penelitian '" + judul + "' secara mandiri sebesar Rp" + nominal);
    }

    @Override
    public void ajukanDanaPenelitian(String judul, double nominal, Lecturer pembimbing) throws PenelitianException {
        System.out.println("Dosen " + nama + " mengajukan dana penelitian '" + judul + "' sebesar Rp" + nominal + " (Didampingi oleh " + pembimbing.getNama() + ")");
    }
}
