public class Order {

    private String orderId;
    private String customerName;
    private String restaurantName;
    private String deliveryAddress;
    private String paymentMethod;
    private boolean priorityDelivery;
    private String instructions;

    // Constructor 1: Only mandatory fields
    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }

    // Constructor 2: With restaurant
    public Order(String orderId, String customerName,
                 String restaurantName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.restaurantName = restaurantName;
    }

    // Constructor 3: With address and payment
    public Order(String orderId, String customerName,
                 String restaurantName,
                 String deliveryAddress,
                 String paymentMethod) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.restaurantName = restaurantName;
        this.deliveryAddress = deliveryAddress;
        this.paymentMethod = paymentMethod;
    }

    // Constructor 4: With all fields
    public Order(String orderId, String customerName,
                 String restaurantName,
                 String deliveryAddress,
                 String paymentMethod,
                 boolean priorityDelivery,
                 String instructions) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.restaurantName = restaurantName;
        this.deliveryAddress = deliveryAddress;
        this.paymentMethod = paymentMethod;
        this.priorityDelivery = priorityDelivery;
        this.instructions = instructions;
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("Restaurant: " + restaurantName);
        System.out.println("Address: " + deliveryAddress);
        System.out.println("Payment: " + paymentMethod);
        System.out.println("Priority: " + priorityDelivery);
        System.out.println("Instructions: " + instructions);
    }
}