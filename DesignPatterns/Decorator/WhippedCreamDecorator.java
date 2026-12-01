public class WhippedCreamDecorator extends CoffeeDecorator {

    public WhippedCreamDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 25.0;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Whipped Cream";
    }
}