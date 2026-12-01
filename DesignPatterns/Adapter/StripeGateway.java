public class StripeGateway {

    public void chargeCustomer(double amount) {
        System.out.println(
            "Stripe: Payment of ₹" + amount + " processed"
        );
    }
}