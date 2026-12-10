package parking;
public class UPIPaymentStrategy implements PaymentStrategy {

    @Override
    public PaymentMethod getPaymentMethod() {
        return PaymentMethod.UPI;
    }

    @Override
    public void processPayment(Payment payment) {

        System.out.println("Processing UPI payment...");

        // Simulated successful gateway response
        payment.markSuccessful();
    }
}
