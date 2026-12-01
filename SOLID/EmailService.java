public class EmailService{
    public void sendConfirmationEmail(NewOrder order){
        System.out.println("Confirmation email sent for Order:" + order.getOrderId() + "!");
    }
};