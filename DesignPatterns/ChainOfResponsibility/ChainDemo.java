public class ChainDemo {

    public static void main(String[] args) {

        // Create handlers
        OrderHandler authentication =
                new AuthenticationHandler();

        OrderHandler address =
                new AddressHandler();

        OrderHandler payment =
                new PaymentHandler();

        OrderHandler restaurant =
                new RestaurantHandler();

        // Build the chain
        authentication.setNext(address);
        address.setNext(payment);
        payment.setNext(restaurant);

        // Create an order request
        OrderRequest request = new OrderRequest(
                true,   // Customer authenticated
                true,   // Valid address
                true,   // Payment successful
                true    // Restaurant available
        );

        // Start processing
        System.out.println("----- Order Validation -----");

        authentication.handle(request);

        System.out.println("Order confirmed!");
    }
}