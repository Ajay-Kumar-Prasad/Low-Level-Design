public class CheckoutService {

    public void checkout(
            PaymentProcessor processor,
            double amount) {

        processor.pay(amount);
    }
}