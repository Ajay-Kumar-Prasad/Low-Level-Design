public class NewOrder {

    private final String orderId;
    private final String customerName;
    private final String restaurantName;
    private final String deliveryAddress;
    private final String paymentMethod;
    private final boolean priorityDelivery;
    private final String instructions;

    // Private constructor
    private NewOrder(Builder builder) {

        this.orderId = builder.orderId;
        this.customerName = builder.customerName;
        this.restaurantName = builder.restaurantName;
        this.deliveryAddress = builder.deliveryAddress;
        this.paymentMethod = builder.paymentMethod;
        this.priorityDelivery = builder.priorityDelivery;
        this.instructions = builder.instructions;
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

    // Static nested Builder class
    public static class Builder {

        private String orderId;
        private String customerName;
        private String restaurantName;
        private String deliveryAddress;
        private String paymentMethod;
        private boolean priorityDelivery;
        private String instructions;

        // Mandatory fields
        public Builder(String orderId, String customerName) {
            this.orderId = orderId;
            this.customerName = customerName;
        }

        // Optional fields
        public Builder restaurantName(String restaurantName) {
            this.restaurantName = restaurantName;
            return this;
        }

        public Builder deliveryAddress(String deliveryAddress) {
            this.deliveryAddress = deliveryAddress;
            return this;
        }

        public Builder paymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        public Builder priorityDelivery(boolean priorityDelivery) {
            this.priorityDelivery = priorityDelivery;
            return this;
        }

        public Builder instructions(String instructions) {
            this.instructions = instructions;
            return this;
        }

        // Build final Order object
        public NewOrder build() {

            if (orderId == null || orderId.isBlank()) {
                throw new IllegalStateException("Order ID is required");
            }

            if (customerName == null || customerName.isBlank()) {
                throw new IllegalStateException("Customer name is required");
            }

            return new NewOrder(this);
        }
    }
}