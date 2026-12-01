public class ConfirmedState extends BaseOrderState {

    public ConfirmedState(OrderContext order) {
        super(order);
    }

    @Override
    public void startPreparing() {
        System.out.println("Restaurant started preparing order");

        order.setState(new PreparingState(order));
    }

    @Override
    public void cancel() {
        System.out.println("Order cancelled");

        order.setState(new CancelledState(order));
    }
}