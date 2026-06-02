package com.stis.oop.abs_intface;

public abstract class CivitasAkademika {
    protected String id;
    protected String nama;
    protected String email;
    protected String statusAktif;

    public CivitasAkademika(String id, String nama, String email, String statusAktif) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.statusAktif = statusAktif;
    }

    public void login(String email, String password) {
        // Logika verifikasi email dan password ke database (simulasi)
        if (this.email.equals(email)) {
            System.out.println(nama + " (" + id + ") berhasil login.");
        } else {
            System.out.println("Login gagal untuk " + email);
        }
    }

    public void logout() {
        // Menghapus session pengguna (simulasi)
        System.out.println(nama + " berhasil logout. Session dihapus.");
    }

    public abstract void tampilkanDashboard();

    public String getNama() {
        return nama;
    }

    public String getId() {
        return id;
    }
}
