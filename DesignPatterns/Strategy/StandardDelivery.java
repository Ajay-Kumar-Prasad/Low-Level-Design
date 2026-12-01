public class StandardDelivery implements DeliveryStrategy {

    @Override
    public double calculateDeliveryFee(double orderAmount) {
        return 30.0;
    }
}