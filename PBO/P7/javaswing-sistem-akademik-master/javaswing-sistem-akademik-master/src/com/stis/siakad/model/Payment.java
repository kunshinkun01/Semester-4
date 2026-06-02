package com.stis.siakad.model;

public class Payment {
    private String id;
    private String nim;
    private int amount;
    private String method;
    private String date;

    public Payment(String id, String nim, int amount, String method, String date) {
        this.id = id;
        this.nim = nim;
        this.amount = amount;
        this.method = method;
        this.date = date;
    }

    public String getId() { return id; }
    public String getNim() { return nim; }
    public int getAmount() { return amount; }
    public String getMethod() { return method; }
    public String getDate() { return date; }

    @Override
    public String toString() {
        return "Pembayaran [ID=" + id + ", NIM=" + nim + ", Jumlah=" + amount + ", Metode=" + method + ", Tanggal=" + date + "]";
    }
}
