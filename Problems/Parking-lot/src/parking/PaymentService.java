package parking;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PaymentService {

    private final Map<String, Payment> payments;

    public PaymentService() {
        this.payments = new ConcurrentHashMap<>();
    }

    public Payment processPayment(
            String ticketId,
            BigDecimal amount,
            PaymentStrategy strategy) {

        if (strategy == null) {
            throw new IllegalArgumentException(
                "Payment strategy cannot be null"
            );
        }

        Payment payment = new Payment(
            ticketId,
            amount,
            strategy.getPaymentMethod()
        );

        payments.put(payment.getPaymentId(), payment);

        try {
            strategy.processPayment(payment);

            if (payment.getStatus() == PaymentStatus.PENDING) {
                throw new IllegalStateException(
                    "Payment strategy did not complete the transaction"
                );
            }

            return payment;

        } catch (RuntimeException exception) {

            if (payment.getStatus() == PaymentStatus.PENDING) {
                payment.markFailed();
            }

            throw exception;
        }
    }

    public Payment getPayment(String paymentId) {
        return payments.get(paymentId);
    }

    public Map<String, Payment> getAllPayments() {
        return Map.copyOf(payments);
    }
}
