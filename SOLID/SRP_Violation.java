import java.util.*;
/*
It states the a class should have only one reason to change i.e. a class should have only one responsibility
In the given example, Order service have multiple responsibilities like store order information, calculate 
price, save order to database, send email confimation, etc.
*/

class Order{
    private String orderId;
    private String itemName;
    private double price;
    private int quantity;

    public Order(String orderId, String itemName, double price, int quantity){
        this.orderId = orderId;
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    // Responsibility 1: calculate total price
    public double calculateTotalPrice(){
        return price * quantity;
    }

    // Responsibility 2: Save Order
    public void saveOrder(){
        System.out.println("Order saved!");
    }

    // Responsibility 3: Send Notifications
    public void sendEmail(){
        System.out.println("Notification mail sent!");
    }

    // Responsibility 4: GenerateInvoice
    public  void generateInvoice(){
        System.out.println("Invoice generated!");
    }
};

public class SRP_Violation{
    public static void main(String[] args) {
        Order order1 = new Order("ORD101", "Pizza", 99, 3);
        System.out.println("Total price: " + order1.calculateTotalPrice());
        order1.saveOrder();
        order1.sendEmail();
        order1.generateInvoice();

    }
}