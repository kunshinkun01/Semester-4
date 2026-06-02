package com.stis.oop.abs_intface;

public class Staff extends CivitasAkademika implements IManajemenKeuangan {
    private String unitKerja;

    public Staff(String id, String nama, String email, String statusAktif, String unitKerja) {
        super(id, nama, email, statusAktif);
        this.unitKerja = unitKerja;
    }

    @Override
    public void tampilkanDashboard() {
        System.out.println("--- Dashboard Staf (Tendik) ---");
        System.out.println("Nama: " + nama);
        System.out.println("Unit Kerja: " + unitKerja);
        System.out.println("Grafik Realisasi Pembayaran Mahasiswa: 85%");
    }

    @Override
    public void buatTagihan(Student m) {
        System.out.println("Staf " + nama + " membuat tagihan UKT untuk mahasiswa " + m.getNama());
    }

    @Override
    public void konfirmasiPembayaran() {
        System.out.println("Staf " + nama + " mengonfirmasi pembayaran UKT.");
    }
}
