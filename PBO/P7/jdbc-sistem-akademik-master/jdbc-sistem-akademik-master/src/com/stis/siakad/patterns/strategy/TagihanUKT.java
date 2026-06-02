package com.stis.siakad.patterns.strategy;

import com.stis.siakad.model.Payment;
import com.stis.siakad.repository.PaymentRepository;
import java.time.LocalDate;
import java.util.UUID;

public class TagihanUKT {
    private int amount;
    private PaymentStrategy paymentMethod;
    private PaymentRepository repository;

    public TagihanUKT(int amount) {
        this.amount = amount;
        this.repository = new PaymentRepository();
    }

    public void setPaymentMethod(PaymentStrategy paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void bayar(String nim) {
        if (paymentMethod == null) {
            System.out.println("[SIAKAD] Silakan pilih metode pembayaran terlebih dahulu.");
        } else {
            paymentMethod.pay(amount);
            // Simpan ke database
            String id = "TRX-" + UUID.randomUUID().toString().substring(0, 8);
            String method = paymentMethod.getClass().getSimpleName().replace("Payment", "");
            Payment p = new Payment(id, nim, amount, method, LocalDate.now().toString());
            repository.save(p);
            System.out.println("[SIAKAD] Pembayaran UKT dicatat di sistem.");
        }
    }

    public void hapusPembayaran(String id) {
        repository.delete(id);
    }
}
