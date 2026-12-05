public class FoodOrderFacade {

    private OrderValidator validator;
    private PaymentService payment;
    private RestaurantService restaurant;
    private DeliveryService delivery;
    private NotificationService notification;

    // Constructor
    public FoodOrderFacade() {

        validator = new OrderValidator();
        payment = new PaymentService();
        restaurant = new RestaurantService();
        delivery = new DeliveryService();
        notification = new NotificationService();
    }

    // Simplified interface
    public void placeOrder() {

        System.out.println("Placing order...\n");

        validator.validateOrder();

        payment.processPayment();

        restaurant.prepareFood();

        delivery.assignDeliveryPartner();

        notification.sendConfirmation();

        System.out.println("\nOrder placed successfully!");
    }
}