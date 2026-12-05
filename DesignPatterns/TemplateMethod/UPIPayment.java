class UPIPayment extends PaymentProcessor {

    @Override
    protected void validatePayment() {
        System.out.println("Validating UPI ID...");
    }

    @Override
    protected void authenticateCustomer() {
        System.out.println("Authenticating using UPI PIN...");
    }

    @Override
    protected void executePayment(double amount) {
        System.out.println(
            "Processing UPI payment: Rs. " + amount
        );
    }
}
