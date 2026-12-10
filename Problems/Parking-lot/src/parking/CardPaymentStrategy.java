package parking;

public class CardPaymentStrategy implements PaymentStrategy {

    @Override
    public PaymentMethod getPaymentMethod() {
        return PaymentMethod.CARD;
    }

    @Override
    public void processPayment(Payment payment) {

        System.out.println("Processing card payment...");

        payment.markSuccessful();
    }
}
