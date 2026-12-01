public class NewCashOnDelivery implements CashPayment, Refundable, ReceiptGenerator {

    private double amount;

    public NewCashOnDelivery(double amount) {
        this.amount = amount;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public void collectCash() {
        System.out.println(
            "Cash collected: Rs. " + amount
        );
    }

    public void refundPayment(double amount) {
        System.out.println("COD refund processed");
    }

    public void generateReceipt() {
        System.out.println("COD receipt generated");
    }
}