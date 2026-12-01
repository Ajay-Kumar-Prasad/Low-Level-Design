/*
Dependency Inversion Principle;
High-level modules should not depend on low-level modules. Both should depend on abstractions.
 */

// Method injection: 
public class DIP {
    public static void main(String[] args) {

        NewPaymentService service = new NewPaymentService();

        OnlinePayment upi = new NewUPIPayment(450.0);
        OnlinePayment card = new NewCreditCardPayment(750.0);

        service.makePayment(upi);
        service.makePayment(card);
    }
}

// Constructor injection: 
// Constructor injection means passing the required dependency through a class constructor instead of passing it every time you call a method.
// public class DIP {
//     public static void main(String[] args) {

//         OnlinePayment upi = new NewUPIPayment(450.0);
//         NewPaymentService upiService = new NewPaymentService(upi);

//         upiService.makePayment();

//         OnlinePayment card = new NewCreditCardPayment(750.0);
//         NewPaymentService cardService = new NewPaymentService(card);

//         cardService.makePayment();
//     }
// }