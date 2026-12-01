public class PreparingState extends BaseOrderState {

    public PreparingState(OrderContext order) {
        super(order);
    }

    @Override
    public void dispatch() {
        System.out.println("Order is out for delivery");

        order.setState(new OutForDeliveryState(order));
    }
}