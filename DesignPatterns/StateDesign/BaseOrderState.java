public abstract class BaseOrderState implements OrderState {

    protected OrderContext order;

    public BaseOrderState(OrderContext order) {
        this.order = order;
    }

    @Override
    public void confirm() {
        System.out.println("Cannot confirm order in current state");
    }

    @Override
    public void startPreparing() {
        System.out.println("Cannot prepare order in current state");
    }

    @Override
    public void dispatch() {
        System.out.println("Cannot dispatch order in current state");
    }

    @Override
    public void deliver() {
        System.out.println("Cannot deliver order in current state");
    }

    @Override
    public void cancel() {
        System.out.println("Cannot cancel order in current state");
    }
}