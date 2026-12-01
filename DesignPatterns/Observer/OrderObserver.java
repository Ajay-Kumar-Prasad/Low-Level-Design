public interface OrderObserver {
    void update(String orderId, String status);
}
//CustomerNotifier, RestaurantNotifier, and DeliveryPartnerNotifier are Observers.