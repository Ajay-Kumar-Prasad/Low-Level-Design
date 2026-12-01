/*
Design problem: Each time a new delivery service is added, we need to modify the class
 */
public class OldDeliveryService {

    public double calculateDeliveryFee(
            String deliveryType,
            double orderAmount) {

        if (deliveryType.equals("STANDARD")) {
            return 30;
        }
        else if (deliveryType.equals("EXPRESS")) {
            return 80;
        }
        else if (deliveryType.equals("FREE")) {
            return 0;
        }

        return -1;
    }
}