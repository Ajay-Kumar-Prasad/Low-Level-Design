public interface OrderHandler {

    void setNext(OrderHandler next);

    void handle(OrderRequest request);
}