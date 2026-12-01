/*
Implement only the interfaces a class needs
 */
public class NewUPIPayment implements OnlinePayment, Refundable, ReceiptGenerator {

    private double amount;

    public NewUPIPayment(double amount) {
        this.amount = amount;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public void processPayment() {
        System.out.println(
            "UPI payment successful: Rs. " + amount
        );
    }

    public void refundPayment(double amount) {
        System.out.println("UPI refund processed");
    }

    public void generateReceipt() {
        System.out.println("UPI receipt generated");
    }
}