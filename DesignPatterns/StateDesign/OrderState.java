public interface OrderState {

    void confirm();

    void startPreparing();

    void dispatch();

    void deliver();

    void cancel();
}