public class AddressHandler extends BaseOrderHandler {

    @Override
    public void handle(OrderRequest request) {

        System.out.println("Checking delivery address...");

        if (!request.hasValidAddress()) {
            System.out.println("Order rejected: Invalid delivery address.");
            return;
        }

        System.out.println("Delivery address verified.");

        passToNext(request);
    }
}