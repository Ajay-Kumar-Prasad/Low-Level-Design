import java.util.*;

// old payment service: need to change each time a new payment method is added.
public class PaymentService {

    public void processPayment(String method, double amount) {

        if (method.equals("UPI")) {
            System.out.println("Processing UPI payment");
        }

        else if (method.equals("CREDIT_CARD")) {
            System.out.println("Processing Credit Card");
        }

        else if (method.equals("DEBIT_CARD")) {
            System.out.println("Processing Debit Card");
        }

        else if (method.equals("NET_BANKING")) {
            System.out.println("Processing Net Banking");
        }

        else if (method.equals("WALLET")) {
            System.out.println("Processing Wallet");
        }

        else if (method.equals("CASH_ON_DELIVERY")) {
            System.out.println("Cash on Delivery selected");
        }
    }
};