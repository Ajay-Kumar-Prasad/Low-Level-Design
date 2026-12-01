public class StripeAdapter implements PaymentProcessor {

    private StripeGateway gateway;

    public StripeAdapter(StripeGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public void pay(double amount) {

        gateway.chargeCustomer(amount);
    }
}