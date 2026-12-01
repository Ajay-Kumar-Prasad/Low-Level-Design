import java.util.ArrayList;
import java.util.List;

public class OrderStatusTracker implements OrderSubject {

    private String orderId;
    private String status;

    private List<OrderObserver> observers = new ArrayList<>();

    public OrderStatusTracker(String orderId) {
        this.orderId = orderId;
        this.status = "ORDER PLACED";
    }

    @Override
    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {

        for (OrderObserver observer : observers) {
            observer.update(orderId, status);
        }
    }

    public void setStatus(String status) {

        this.status = status;

        System.out.println("\nOrder status updated: " + status);

        notifyObservers();
    }
}