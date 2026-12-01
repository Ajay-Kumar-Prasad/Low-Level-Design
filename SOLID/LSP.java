/*
Liskov Substitution Principle:
Objects of a superclass should be replaceable with objects of its subclasses without 
affecting the correctness of the program.

If class B inherits from class A, we should be able to use B wherever A is expected, 
without breaking the application's expected behaviour.
 */

public class LSP {

    public static void main(String[] args) {

        NewOrder order = new NewOrder("ORD101", "Pizza", 200, 2);

        NewPaymentService service = new NewPaymentService();

        PaymentMethod upi = new UPIPayment();
        PaymentMethod card = new CreditCardPayment();
        PaymentMethod cod = new CashOnDelivery();

        service.processPayment(upi, order.calculateTotalPrice());

        service.processPayment(card, order.calculateTotalPrice());

        /*
        when we pass CashOnDelivery, the service breaks because COD 
        cannot fulfil the behaviour promised by the interface
         */
        service.processPayment(cod, order.calculateTotalPrice());
    }
}