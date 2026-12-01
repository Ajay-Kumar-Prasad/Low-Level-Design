public class LSP_Corrected{
    public static void main(String[] args){
        NewOrder order = new NewOrder("ORD105", "French Fries", 150, 3);

        NewPaymentService onlineService = new NewPaymentService();
        DeliveryPaymentService deliveryService = new DeliveryPaymentService();

        OnlinePayment upi = new NewUPIPayment(order.calculateTotalPrice());
        OnlinePayment card = new NewCreditCardPayment(
            order.calculateTotalPrice()
        );
        CashPayment cod = new NewCashOnDelivery(
            order.calculateTotalPrice()
        );
        onlineService.makePayment(upi);
        onlineService.makePayment(card);
        deliveryService.collectPayment(cod);
    }
};