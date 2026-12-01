public class WalletPayment implements PaymentMethod {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Wallet: " + amount);
    }
}