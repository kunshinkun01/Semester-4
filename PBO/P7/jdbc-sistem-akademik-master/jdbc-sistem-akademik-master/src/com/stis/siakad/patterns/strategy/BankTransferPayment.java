package com.stis.siakad.patterns.strategy;

public class BankTransferPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("[Strategy] Membayar Rp" + amount + " melalui Transfer Bank.");
    }
}
