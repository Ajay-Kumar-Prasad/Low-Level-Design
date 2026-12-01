public class StepBuilderDemo {

    public static void main(String[] args) {

        Order order = Order.builder()
                .orderId("ORD101")
                .customerName("Ajay")
                .restaurantName("Pizza Palace")
                .deliveryAddress("Hyderabad")
                .paymentMethod("UPI")
                .priorityDelivery(true)
                .build();

        order.displayOrder();
    }
}

/*
The Step Builder Pattern is an advanced variation of the Builder Pattern that forces developers 
to follow a specific sequence of steps while constructing an object.
In a normal Builder, developers can call methods in almost any order and may forget mandatory fields.
Step Builder solves this by using multiple interfaces to control which method can be called next.
 */