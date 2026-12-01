public class CashOnDelivery implements PaymentMethod {

    @Override
    public void processPayment(double amount) {

        throw new UnsupportedOperationException(
            "COD cannot process payment immediately"
        );
    }
}
/*
Problem: COD collects money when the delivery partner delivers the food, 
not when the customer places the order.
But our interface forces COD to implement processPayment()
 */