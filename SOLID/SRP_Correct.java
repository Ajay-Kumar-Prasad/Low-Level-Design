import java.util.*;

/*
The correct implementation: Order class has single responsibility to calculate price
Divide responsiblity into three classes : OrderService, EmailService, InvoiceGenerator
*/

//main order class
class NewOrder{
    private String orderId;
    private String itemName;
    private double price;
    private int quantity;

    public NewOrder(String orderId, String itemName, double price, int quantity){
        this.orderId = orderId;
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    public double calculateTotalPrice(){
        return price * quantity;
    }
    public String getOrderId() {
        return orderId;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }
};

public class SRP_Correct {
    public static void main(String[] args) {
        NewOrder order = new NewOrder(
            "ORD101", "Pizza", 250, 2
        );

        OrderRepository repository = new OrderRepository();
        EmailService emailService = new EmailService();
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();

        System.out.println("Total: " + order.calculateTotalPrice());

        repository.save(order);
        emailService.sendConfirmationEmail(order);
        invoiceGenerator.generateInvoice(order);
    }
}
