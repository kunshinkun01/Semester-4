package patterns.strategy;

public class TagihanUKT {
    private int amount;
    private PaymentStrategy paymentMethod;

    public TagihanUKT(int amount) {
        this.amount = amount;
    }

    public void setPaymentMethod(PaymentStrategy paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void bayar() {
        if (paymentMethod == null) {
            System.out.println("[SIAKAD] Silakan pilih metode pembayaran terlebih dahulu.");
        } else {
            paymentMethod.pay(amount);
        }
    }
}
