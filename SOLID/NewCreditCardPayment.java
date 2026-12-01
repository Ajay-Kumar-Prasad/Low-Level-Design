public class NewCreditCardPayment implements OnlinePayment, Refundable, ReceiptGenerator{

    private double amount;

    public NewCreditCardPayment(double amount) {
        this.amount = amount;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public void processPayment() {
        System.out.println(
            "Credit Card payment successful: Rs. " + amount
        );
    }

    public void refundPayment(double amount) {
        System.out.println("Card refund processed");
    }

    public void generateReceipt() {
        System.out.println("Card receipt generated");
    }
}