/*
Problem: Whenever the order status changes, multiple people or systems need to know about it.
Need to modify OrderService each time a new service is added
*/
public class OrderService {

    public void updateOrderStatus(String status) {

        System.out.println("Order status: " + status);

        // Notify customer
        System.out.println("Sending notification to customer");

        // Notify restaurant
        System.out.println("Notifying restaurant");

        // Notify delivery partner
        System.out.println("Notifying delivery partner");
    }
}