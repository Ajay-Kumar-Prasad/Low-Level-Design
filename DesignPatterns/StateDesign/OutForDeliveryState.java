public class OutForDeliveryState extends BaseOrderState {

    public OutForDeliveryState(OrderContext order) {
        super(order);
    }

    @Override
    public void deliver() {
        System.out.println("Order successfully delivered");

        order.setState(new DeliveredState(order));
    }
}