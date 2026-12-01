public class Order {

    private final String orderId;
    private final String customerName;
    private final String restaurantName;
    private final String deliveryAddress;
    private final String paymentMethod;
    private final boolean priorityDelivery;

    private Order(
            String orderId,
            String customerName,
            String restaurantName,
            String deliveryAddress,
            String paymentMethod,
            boolean priorityDelivery) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.restaurantName = restaurantName;
        this.deliveryAddress = deliveryAddress;
        this.paymentMethod = paymentMethod;
        this.priorityDelivery = priorityDelivery;
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("Restaurant: " + restaurantName);
        System.out.println("Address: " + deliveryAddress);
        System.out.println("Payment: " + paymentMethod);
        System.out.println("Priority: " + priorityDelivery);
    }

    // STEP 1: Enter Order ID
    public interface OrderIdStep {
        CustomerStep orderId(String orderId);
    }

    // STEP 2: Enter Customer Name
    public interface CustomerStep {
        RestaurantStep customerName(String customerName);
    }

    // STEP 3: Enter Restaurant Name
    public interface RestaurantStep {
        AddressStep restaurantName(String restaurantName);
    }

    // STEP 4: Enter Delivery Address
    public interface AddressStep {
        OptionalStep deliveryAddress(String address);
    }

    // STEP 5: Optional configurations and build
    public interface OptionalStep {

        OptionalStep paymentMethod(String paymentMethod);

        OptionalStep priorityDelivery(boolean priority);

        Order build();
    }

    // Concrete implementation of all steps
    public static class Builder implements
            OrderIdStep,
            CustomerStep,
            RestaurantStep,
            AddressStep,
            OptionalStep {

        private String orderId;
        private String customerName;
        private String restaurantName;
        private String deliveryAddress;
        private String paymentMethod;
        private boolean priorityDelivery;

        private Builder() {}

        @Override
        public CustomerStep orderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        @Override
        public RestaurantStep customerName(String customerName) {
            this.customerName = customerName;
            return this;
        }

        @Override
        public AddressStep restaurantName(String restaurantName) {
            this.restaurantName = restaurantName;
            return this;
        }

        @Override
        public OptionalStep deliveryAddress(String address) {
            this.deliveryAddress = address;
            return this;
        }

        @Override
        public OptionalStep paymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        @Override
        public OptionalStep priorityDelivery(boolean priority) {
            this.priorityDelivery = priority;
            return this;
        }

        @Override
        public Order build() {
            return new Order(
                    orderId,
                    customerName,
                    restaurantName,
                    deliveryAddress,
                    paymentMethod,
                    priorityDelivery
            );
        }
    }

    // Entry point
    public static OrderIdStep builder() {
        return new Builder();
    }
}