package model;

public class CryptoPaymentStrategy implements PaymentStrategy {
    private String walletAddress;

    public CryptoPaymentStrategy(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    @Override
    public boolean validate() {
        return !walletAddress.isEmpty();
    }

    @Override
    public double calculateFee(double amount) {
        return 2;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Pay complete");
    }
}
