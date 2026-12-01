public class FactoryDemo {

    public static void main(String[] args) {

        // Create UPI payment through factory
        OnlinePayment upi =
                PaymentFactory.createPayment("UPI", 500.0);

        upi.processPayment();


        // Create Credit Card payment through factory
        OnlinePayment card =
                PaymentFactory.createPayment("CARD", 1000.0);

        card.processPayment();
    }
}