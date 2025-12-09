package model;

public class PaymentProcessor extends Payment {
    public PaymentProcessor(double amount, PaymentStrategy strategy) {
        super(amount, strategy);
    }
}

