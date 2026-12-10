package parking;

public interface PaymentStrategy {

    PaymentMethod getPaymentMethod();

    void processPayment(Payment payment);
}
