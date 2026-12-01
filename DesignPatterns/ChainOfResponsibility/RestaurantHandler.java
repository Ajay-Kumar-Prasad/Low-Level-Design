public class RestaurantHandler extends BaseOrderHandler {

    @Override
    public void handle(OrderRequest request) {

        System.out.println("Checking restaurant availability...");

        if (!request.isRestaurantAvailable()) {
            System.out.println("Order rejected: Restaurant unavailable.");
            return;
        }

        System.out.println("Restaurant is accepting orders.");

        passToNext(request);
    }
}