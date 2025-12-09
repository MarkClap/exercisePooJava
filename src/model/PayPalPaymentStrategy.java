package model;

public class PayPalPaymentStrategy implements PaymentStrategy {
    private String email;

    public PayPalPaymentStrategy(String email) {
        this.email = email;
    }

    @Override
    public boolean validate() {
        return email.contains("@");
    }

    @Override
    public double calculateFee(double amount) {
        return amount * 5 / 100;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Pay complete");
    }
}
