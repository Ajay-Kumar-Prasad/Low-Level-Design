public class InvoiceGenerator{
    public void generateInvoice(NewOrder order){
        System.out.println("    INVOICE     ");
        System.out.println("Order: " + order.getOrderId());
        System.out.println("Item: " + order.getItemName());
        System.out.println("Quantity: " + order.getQuantity());
        System.out.println("Total: " + order.calculateTotalPrice());
    }
};