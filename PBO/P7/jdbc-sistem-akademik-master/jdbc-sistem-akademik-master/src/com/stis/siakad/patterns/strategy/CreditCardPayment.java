package com.stis.siakad.patterns.strategy;

public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("[Strategy] Membayar Rp" + amount + " melalui Kartu Kredit.");
    }
}
