public abstract class BaseOrderHandler implements OrderHandler {

    protected OrderHandler next;

    @Override
    public void setNext(OrderHandler next) {
        this.next = next;
    }

    protected void passToNext(OrderRequest request) {

        if (next != null) {
            next.handle(request);
        }
    }
}