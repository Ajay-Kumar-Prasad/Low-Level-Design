public class Main {

    public static void main(String[] args) {

        OldDeliveryService service = new OldDeliveryService();

        double fee = service.calculateDeliveryFee(
            "EXPRESS", 1000
        );

        System.out.println("Delivery fee: " + fee);
    }
}