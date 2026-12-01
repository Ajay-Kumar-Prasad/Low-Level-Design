public class FreeDelivery implements DeliveryStrategy {

    @Override
    public double calculateDeliveryFee(double orderAmount) {
        return 0.0;
    }
}