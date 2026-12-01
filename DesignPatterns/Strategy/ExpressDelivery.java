public class ExpressDelivery implements DeliveryStrategy {

    @Override
    public double calculateDeliveryFee(double orderAmount) {
        return 80.0;
    }
}