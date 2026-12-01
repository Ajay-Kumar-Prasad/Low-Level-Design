public class RazorpayAdapter implements PaymentProcessor {

    private RazorpayGateway gateway;

    public RazorpayAdapter(RazorpayGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public void pay(double amount) {

        gateway.makePayment(amount);
    }
}