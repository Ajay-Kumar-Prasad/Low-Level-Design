class PlaceOrderCommand implements Command {

    private final OrderService orderService;
    private final String orderId;

    public PlaceOrderCommand(
        OrderService orderService,
        String orderId
    ) {
        this.orderService = orderService;
        this.orderId = orderId;
    }

    @Override
    public void execute() {
        orderService.placeOrder(orderId);
    }
}