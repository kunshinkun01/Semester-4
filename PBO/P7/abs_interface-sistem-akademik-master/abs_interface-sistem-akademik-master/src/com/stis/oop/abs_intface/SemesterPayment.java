package com.stis.oop.abs_intface;

public class SemesterPayment {
    private Student student;
    private double amount;
    private String method;
    private boolean isSuccess;

    public static final double MIN_PAYMENT = 6000000;
    public static final double MAX_PAYMENT = 15000000;

    public SemesterPayment(Student student) {
        this.student = student;
        this.isSuccess = false;
    }

    public void pay(double amount, String method) throws PaymentException {
        System.out.println("Memproses pembayaran untuk " + student.getNama() + " sebesar Rp" + amount + " melalui " + method + "...");
        
        if (amount < MIN_PAYMENT) {
            throw new PaymentException("Pembayaran Gagal: Biaya semester minimal Rp6.000.000. Jumlah yang dibayarkan: Rp" + amount);
        }
        
        if (amount > MAX_PAYMENT) {
            throw new PaymentException("Pembayaran Gagal: Biaya semester maksimal Rp15.000.000. Jumlah yang dibayarkan: Rp" + amount);
        }

        this.amount = amount;
        this.method = method;
        this.isSuccess = true;
        System.out.println("Pembayaran Berhasil! " + student.getNama() + " telah membayar Rp" + amount + " menggunakan " + method + ".");
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public double getAmount() {
        return amount;
    }

    public String getMethod() {
        return method;
    }
}
