package model;

public interface PaymentStrategy {
    boolean validate();
    double calculateFee(double amount);
    void pay(double amount);
}
