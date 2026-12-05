public class Main {

    public static void main(String[] args) {

        // Receiver
        OrderService orderService = new OrderService();

        // Concrete Commands
        Command placeOrder =
            new PlaceOrderCommand(orderService, "ORD101");

        Command cancelOrder =
            new CancelOrderCommand(orderService, "ORD102");

        // Invoker
        CommandInvoker invoker = new CommandInvoker();

        // Execute commands
        invoker.executeCommand(placeOrder);

        invoker.executeCommand(cancelOrder);
    }
}