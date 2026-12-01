public class NewUPIPayment implements OnlinePayment {

    private double amount;

    public NewUPIPayment(double amount) {
        this.amount = amount;
    }

    @Override
    public void processPayment() {
        System.out.println("UPI payment processed: " + amount);
    }
}