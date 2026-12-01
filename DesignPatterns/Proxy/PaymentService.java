public interface PaymentService {
    void processPayment(double amount);
}
// Both the real payment gateway and its proxy will implement this interface.