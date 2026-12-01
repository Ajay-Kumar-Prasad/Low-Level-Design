public class BuilderDemo {

    public static void main(String[] args) {

        // Order 1: All fields
        NewOrder order1 = new NewOrder.Builder("ORD101", "Ajay")
                .restaurantName("Pizza Palace")
                .deliveryAddress("Hyderabad")
                .paymentMethod("UPI")
                .priorityDelivery(true)
                .instructions("Extra cheese")
                .build();

        // Order 2: Only selected fields
        NewOrder order2 = new NewOrder.Builder("ORD102", "Rahul")
                .restaurantName("Burger House")
                .paymentMethod("Credit Card")
                .build();

        // Order 3: Different configuration
        NewOrder order3 = new NewOrder.Builder("ORD103", "Priya")
                .deliveryAddress("Chennai")
                .priorityDelivery(false)
                .build();

        order1.displayOrder();

        System.out.println("\n              ");

        order2.displayOrder();
    }
}