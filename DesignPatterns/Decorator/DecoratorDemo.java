public class DecoratorDemo {

    public static void main(String[] args) {

        // Basic coffee
        Coffee coffee = new BasicCoffee();

        // Add milk
        coffee = new MilkDecorator(coffee);

        // Add caramel
        coffee = new CaramelDecorator(coffee);

        // Add whipped cream
        coffee = new WhippedCreamDecorator(coffee);

        // Display final order
        System.out.println("Order: " + coffee.getDescription());

        System.out.println("Total Cost: ₹" + coffee.getCost());
    }
}