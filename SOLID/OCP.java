import java.util.*;

/*
Open/Closed Principle:
Software entities (classes, modules, functions) should be open for extension but closed for modification.
- Add new functionality
- Avoid changing existing, tested code whenever new functionality is added
 */

public class OCP{
    public static void main(String[] args) {
        NewPaymentService service = new NewPaymentService();
        PaymentMethod payment = new UPIPayment();
        service.processPayment(payment, 800);
        payment = new CreditCardPayment();
        service.processPayment(payment, 1200);
    }
}