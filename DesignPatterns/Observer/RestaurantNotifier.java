public class RestaurantNotifier implements OrderObserver {

    @Override
    public void update(String orderId, String status) {
        System.out.println(
            "Restaurant Notification: Order " +
            orderId + " status changed to " + status
        );
    }
}