public class CustomerNotifier implements OrderObserver {

    @Override
    public void update(String orderId, String status) {
        System.out.println(
            "Customer Notification: Order " +
            orderId + " is now " + status
        );
    }
}
