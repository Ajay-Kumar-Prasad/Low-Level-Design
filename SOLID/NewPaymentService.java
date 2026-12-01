// public class NewPaymentService {
//     public void processPayment(
//         PaymentMethod paymentMethod,double amount) 
//     {
//         paymentMethod.processPayment(amount);
//     }
// };

public class NewPaymentService {
    
    public void makePayment(OnlinePayment payment) {

        payment.processPayment();
    }
}