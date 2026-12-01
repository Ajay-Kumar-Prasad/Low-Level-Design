public class CaramelDecorator extends CoffeeDecorator {

    public CaramelDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 30.0;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Caramel";
    }
}