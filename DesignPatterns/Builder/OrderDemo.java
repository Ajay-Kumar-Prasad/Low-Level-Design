public class OrderDemo {

    public static void main(String[] args) {

        // Only mandatory fields
        Order order1 = new Order(
            "ORD101",
            "Ajay"
        );

        // With restaurant
        Order order2 = new Order(
            "ORD102",
            "Rahul",
            "Pizza Palace"
        );

        // With address and payment
        Order order3 = new Order(
            "ORD103",
            "Amit",
            "Burger House",
            "Hyderabad",
            "UPI"
        );

        // With all fields
        Order order4 = new Order(
            "ORD104",
            "Priya",
            "Pizza Palace",
            "Chennai",
            "Credit Card",
            true,
            "Extra cheese"
        );

        order4.displayOrder();
    }
}

// Problem 1: Too many constructors
// Problem 2: Poor readability
// Problem 3: Difficult maintenance
