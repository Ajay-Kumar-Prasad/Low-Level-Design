public class OrderContext {

    private OrderState currentState;

    public OrderContext() {
        this.currentState = new PlacedState(this);
    }

    public void setState(OrderState state) {
        this.currentState = state;
    }

    public void confirm() {
        currentState.confirm();
    }

    public void startPreparing() {
        currentState.startPreparing();
    }

    public void dispatch() {
        currentState.dispatch();
    }

    public void deliver() {
        currentState.deliver();
    }

    public void cancel() {
        currentState.cancel();
    }
}