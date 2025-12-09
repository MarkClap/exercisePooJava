package view;

import model.*;

public class Main {
    public static void main(String[] args) {

        Payment cardPayment = new PaymentProcessor(
                200,
                new CardPaymentStrategy("1234567890123456")
        );
        cardPayment.process();


        Payment paypalPayment = new PaymentProcessor(
                150,
                new PayPalPaymentStrategy("example@mail.com")
        );
        paypalPayment.process();


        Payment cryptoPayment = new PaymentProcessor(
                300,
                new CryptoPaymentStrategy("WALLET123456789")
        );
        cryptoPayment.process();

    }
}
