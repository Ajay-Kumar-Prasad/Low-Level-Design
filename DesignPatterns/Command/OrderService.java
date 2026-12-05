class OrderService {

    public void placeOrder(String orderId) {
        System.out.println(
            "Placing order: " + orderId
        );
    }

    public void cancelOrder(String orderId) {
        System.out.println(
            "Cancelling order: " + orderId
        );
    }
}
// Receiver The Receiver contains the actual business logic.