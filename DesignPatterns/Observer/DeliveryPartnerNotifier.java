public class DeliveryPartnerNotifier implements OrderObserver {

    @Override
    public void update(String orderId, String status) {
        System.out.println(
            "Delivery Partner Notification: Order " +
            orderId + " status changed to " + status
        );
    }
}