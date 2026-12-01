public class NewCreditCardPayment implements OnlinePayment {

    private double amount;

    public NewCreditCardPayment(double amount) {
        this.amount = amount;
    }

    @Override
    public void processPayment() {
        System.out.println("Credit Card payment processed: " + amount);
    }
}