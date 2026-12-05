public class Main {

    public static void main(String[] args) {

        // Client interacts only with Facade

        FoodOrderFacade facade = new FoodOrderFacade();

        // One method triggers the entire workflow

        facade.placeOrder();
    }
}