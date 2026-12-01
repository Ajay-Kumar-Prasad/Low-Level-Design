public class ExtraShotDecorator extends CoffeeDecorator {

    public ExtraShotDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 40.0;
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Extra Espresso Shot";
    }
}