package parking;

public class CashPaymentStrategy implements PaymentStrategy {

    @Override
    public PaymentMethod getPaymentMethod() {
        return PaymentMethod.CASH;
    }

    @Override
    public void processPayment(Payment payment) {

        System.out.println("Accepting cash payment...");

        payment.markSuccessful();
    }
}
