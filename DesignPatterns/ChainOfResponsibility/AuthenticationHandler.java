public class AuthenticationHandler extends BaseOrderHandler {

    @Override
    public void handle(OrderRequest request) {

        System.out.println("Checking authentication...");

        if (!request.isAuthenticated()) {
            System.out.println("Order rejected: Customer not logged in.");
            return;
        }

        System.out.println("Authentication successful.");

        passToNext(request);
    }
}