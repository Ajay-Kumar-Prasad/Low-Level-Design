public class PlacedState extends BaseOrderState {

    public PlacedState(OrderContext order) {
        super(order);
    }

    @Override
    public void confirm() {
        System.out.println("Order confirmed");

        order.setState(new ConfirmedState(order));
    }

    @Override
    public void cancel() {
        System.out.println("Order cancelled");

        order.setState(new CancelledState(order));
    }
}