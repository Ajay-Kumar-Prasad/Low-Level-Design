/*
Interface Segregation Principle:
Clients should not be forced to depend on methods they do not use.
i.e. UPI cannot collect physical cash. COD does not process an online payment.

solution: Split the interface
 */

public class ISP {

    public static void main(String[] args) {

        // Create UPI payment
        OnlinePayment upi = new NewUPIPayment(450.0);

        // Create Credit Card payment
        OnlinePayment card = new NewCreditCardPayment(750.0);

        // Create Cash on Delivery payment
        CashPayment cod = new NewCashOnDelivery(300.0);

        // Process online payments
        System.out.println("    Online Payments     ");

        upi.processPayment();
        card.processPayment();

        // Collect cash for COD
        System.out.println("\n  Cash on Delivery    ");

        cod.collectCash();

        // Generate receipts
        System.out.println("\n      Receipt Generation      ");

        ReceiptGenerator upiReceipt = (ReceiptGenerator) upi;
        ReceiptGenerator cardReceipt = (ReceiptGenerator) card;
        ReceiptGenerator codReceipt = (ReceiptGenerator) cod;

        upiReceipt.generateReceipt();
        cardReceipt.generateReceipt();
        codReceipt.generateReceipt();
    }
}