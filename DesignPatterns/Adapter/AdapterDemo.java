/*
The Adapter Design Pattern is a structural design pattern that allows two incompatible interfaces to work together.

An Adapter acts as a bridge between two objects that cannot communicate directly because they have different interfaces.

These classes are called Adaptees because their interfaces don't match the interface expected by our application.
 */

public class AdapterDemo {

    public static void main(String[] args) {

        CheckoutService checkout = new CheckoutService();

        // Razorpay
        PaymentProcessor razorpay =
            new RazorpayAdapter(new RazorpayGateway());

        checkout.checkout(razorpay, 1000.0);

        // PayPal
        PaymentProcessor paypal =
            new PayPalAdapter(new PayPalGateway());

        checkout.checkout(paypal, 2000.0);

        // Stripe
        PaymentProcessor stripe =
            new StripeAdapter(new StripeGateway());

        checkout.checkout(stripe, 3000.0);
    }
}

// In Java, multiple inheritance of classes isn't supported, so the traditional class-adapter approach using inheritance is limited.