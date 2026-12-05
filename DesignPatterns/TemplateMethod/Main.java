
public class Main {

    public static void main(String[] args) {

        PaymentProcessor creditCard =
            new CreditCardPayment();

        PaymentProcessor upi =
            new UPIPayment();

        System.out.println("=== Credit Card Payment ===");
        creditCard.processPayment(2500);

        System.out.println("\n=== UPI Payment ===");
        upi.processPayment(1500);
    }
}
