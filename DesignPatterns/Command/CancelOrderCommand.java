class CancelOrderCommand implements Command {

    private final OrderService orderService;
    private final String orderId;

    public CancelOrderCommand(
        OrderService orderService,
        String orderId
    ) {
        this.orderService = orderService;
        this.orderId = orderId;
    }

    @Override
    public void execute() {
        orderService.cancelOrder(orderId);
    }
}