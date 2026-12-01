public class StrategyDemo {

    public static void main(String[] args) {

        double orderAmount = 1000.0;

        // Standard delivery
        NewDeliveryService standardService =
                new NewDeliveryService(new StandardDelivery());

        System.out.println(
            "Standard Fee: " +
            standardService.calculateDeliveryFee(orderAmount)
        );

        // Express delivery
        NewDeliveryService expressService =
                new NewDeliveryService(new ExpressDelivery());

        System.out.println(
            "Express Fee: " +
            expressService.calculateDeliveryFee(orderAmount)
        );

        // Free delivery
        NewDeliveryService freeService =
                new NewDeliveryService(new FreeDelivery());

        System.out.println(
            "Free Fee: " +
            freeService.calculateDeliveryFee(orderAmount)
        );
    }
}