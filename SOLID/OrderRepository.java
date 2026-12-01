// stores order information in database
class OrderRepository{
    public void save(NewOrder order){
        System.out.println("Order: " + order.getOrderId() + " saved to database!");
    }
};