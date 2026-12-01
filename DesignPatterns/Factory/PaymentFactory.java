public class PaymentFactory {

    public static OnlinePayment createPayment(
            String paymentType, double amount) {

        if (paymentType.equalsIgnoreCase("UPI")) {

            return new NewUPIPayment(amount);

        } else if (paymentType.equalsIgnoreCase("CARD")) {

            return new NewCreditCardPayment(amount);

        } else {

            throw new IllegalArgumentException(
                "Invalid payment type: " + paymentType
            );
        }
    }
}