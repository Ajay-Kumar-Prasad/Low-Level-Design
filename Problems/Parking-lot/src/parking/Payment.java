
package parking;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Payment {

    private final String paymentId;
    private final String ticketId;
    private final BigDecimal amount;
    private final PaymentMethod paymentMethod;
    private final LocalDateTime paymentTime;

    private PaymentStatus status;

    public Payment(
            String ticketId,
            BigDecimal amount,
            PaymentMethod paymentMethod) {

        if (ticketId == null || ticketId.isBlank()) {
            throw new IllegalArgumentException("Invalid ticket ID");
        }

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException(
                "Payment amount must be positive"
            );
        }

        this.paymentId = UUID.randomUUID().toString();
        this.ticketId = ticketId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentTime = LocalDateTime.now();
        this.status = PaymentStatus.PENDING;
    }

    public synchronized void markSuccessful() {
        if (status != PaymentStatus.PENDING) {
            throw new IllegalStateException(
                "Payment is not pending"
            );
        }

        status = PaymentStatus.SUCCESS;
    }

    public synchronized void markFailed() {
        if (status != PaymentStatus.PENDING) {
            throw new IllegalStateException(
                "Payment is not pending"
            );
        }

        status = PaymentStatus.FAILED;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public String getTicketId() {
        return ticketId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDateTime getPaymentTime() {
        return paymentTime;
    }

    public synchronized PaymentStatus getStatus() {
        return status;
    }
}
