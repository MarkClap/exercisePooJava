package model;

public abstract class Payment {
    protected double amount;
    protected PaymentStrategy strategy;

    public Payment(double amount, PaymentStrategy strategy) {
        this.amount = amount;
        this.strategy = strategy;
    }

    public void process() {

        System.out.println("==== Pay ====");

        if (!strategy.validate()) {
            throw new RuntimeException("Invalid data for pay.");
        }

        double fee = strategy.calculateFee(amount);
        double total = amount + fee;

        strategy.pay(total);

        System.out.println("commission: " + fee);
        System.out.println("Final amount: " + total);
        System.out.println("========================");
    }
}
