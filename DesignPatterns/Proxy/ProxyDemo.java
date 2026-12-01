public class ProxyDemo {

    public static void main(String[] args) {

        // Authenticated customer
        PaymentService authorizedPayment =
                new PaymentProxy(true);

        authorizedPayment.processPayment(1000.0);

        System.out.println();

        // Unauthenticated customer
        PaymentService unauthorizedPayment =
                new PaymentProxy(false);

        unauthorizedPayment.processPayment(500.0);
    }
}