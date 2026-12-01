public class OldProxyDemo {

    public static void main(String[] args) {

        PaymentGateway gateway = new PaymentGateway();

        gateway.processPayment(1000.0);
    }
}