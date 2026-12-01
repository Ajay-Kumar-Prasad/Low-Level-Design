public class Main {

    public static void main(String[] args) {

        String paymentType = "UPI";

        OnlinePayment payment;

        if (paymentType.equals("UPI")) {
            payment = new NewUPIPayment(500.0);
        }
        else if (paymentType.equals("CARD")) {
            payment = new NewCreditCardPayment(500.0);
        }
        else if (paymentType.equals("WALLET")) {
            payment = new NewWalletPayment(500.0);
        }
        else {
            throw new IllegalArgumentException("Invalid payment type");
        }

        payment.processPayment();
    }
}

// Problem: Every time we add a new payment method, we must modify the object-creation logic in Main
// We want to separate object creation from business logic.
// Instead of creating payment objects directly inside Main, we'll create a separate class responsible for object creation.
// This class is called a Factory.