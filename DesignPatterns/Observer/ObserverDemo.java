public class ObserverDemo {

    public static void main(String[] args) {

        // Create order tracker
        OrderStatusTracker tracker =
                new OrderStatusTracker("ORD105");

        // Create observers
        OrderObserver customer = new CustomerNotifier();

        OrderObserver restaurant = new RestaurantNotifier();

        OrderObserver deliveryPartner =
                new DeliveryPartnerNotifier();

        // Subscribe observers
        tracker.addObserver(customer);
        tracker.addObserver(restaurant);
        tracker.addObserver(deliveryPartner);

        // Update order status
        tracker.setStatus("ORDER CONFIRMED");

        tracker.setStatus("FOOD PREPARING");

        tracker.setStatus("OUT FOR DELIVERY");

        tracker.setStatus("DELIVERED");

        // Unsubscribe an observer
        tracker.removeObserver(restaurant);

        tracker.setStatus("ORDER COMPLETED");
    }
}