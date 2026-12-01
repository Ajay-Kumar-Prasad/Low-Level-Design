public class BasicCoffee implements Coffee {

    @Override
    public double getCost() {
        return 100.0;
    }

    @Override
    public String getDescription() {
        return "Basic Coffee";
    }
}