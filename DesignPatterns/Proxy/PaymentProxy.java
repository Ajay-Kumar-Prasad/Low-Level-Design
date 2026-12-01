public class PaymentProxy implements PaymentService {

    private RealPaymentGateway gateway;
    private boolean authenticated;

    public PaymentProxy(boolean authenticated) {
        this.authenticated = authenticated;
    }

    @Override
    public void processPayment(double amount) {

        // Access control
        if (!authenticated) {
            System.out.println(
                "Access denied: Customer is not authenticated."
            );
            return;
        }

        System.out.println("Authentication successful.");

        // Create real object only when required
        if (gateway == null) {
            gateway = new RealPaymentGateway();
        }

        // Forward request to real object
        gateway.processPayment(amount);
    }
}