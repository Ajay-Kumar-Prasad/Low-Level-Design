public class RealPaymentGateway implements PaymentService {

    @Override
    public void processPayment(double amount) {

        System.out.println(
            "Processing payment through gateway: ₹" + amount
        );

        System.out.println("Payment successful!");
    }
}