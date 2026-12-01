public class PaymentHandler extends BaseOrderHandler {

    @Override
    public void handle(OrderRequest request) {

        System.out.println("Checking payment...");

        if (!request.isPaymentSuccessful()) {
            System.out.println("Order rejected: Payment failed.");
            return;
        }

        System.out.println("Payment successful.");

        passToNext(request);
    }
}