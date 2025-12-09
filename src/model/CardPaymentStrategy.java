package model;

public class CardPaymentStrategy implements PaymentStrategy{
    private String numberCard;

    public CardPaymentStrategy(String numberCard) {
        this.numberCard = numberCard;
    }

    @Override
    public boolean validate() {
        return numberCard.length() >= 16;
    }

    @Override
    public double calculateFee(double amount) {
        return amount * 3.5 / 100;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Pay complete\"");
    }

}
