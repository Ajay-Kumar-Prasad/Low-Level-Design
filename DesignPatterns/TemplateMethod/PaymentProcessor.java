abstract class PaymentProcessor {

    // Template Method
    public final void processPayment(double amount) {

        validatePayment();

        authenticateCustomer();

        executePayment(amount);

        sendConfirmation();

    }

    // Common implementation
    private void sendConfirmation() {
        System.out.println("Payment confirmation sent.");
    }

    // Steps implemented by subclasses
    protected abstract void validatePayment();

    protected abstract void authenticateCustomer();

    protected abstract void executePayment(double amount);
}
