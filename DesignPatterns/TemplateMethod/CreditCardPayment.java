class CreditCardPayment extends PaymentProcessor {

    @Override
    protected void validatePayment() {
        System.out.println("Validating credit card details...");
    }

    @Override
    protected void authenticateCustomer() {
        System.out.println("Authenticating using OTP...");
    }

    @Override
    protected void executePayment(double amount) {
        System.out.println(
            "Processing credit card payment: Rs. " + amount
        );
    }
}
