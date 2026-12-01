/*
Strategy Pattern: instead of different delivery algorithm under same class, we create multiple classes for each.

Three key elements:
1) Strategy interface - Defines a common method for all delivery-fee algorithms.
2) Concrete Strategies - Implement different delivery-fee calculations.
3) Context - use a strategy without knowing its internal calculations.
 */

// Context class
public class NewDeliveryService{

    private DeliveryStrategy strategy;
    public NewDeliveryService(DeliveryStrategy strategy){
        this.strategy = strategy;
    }
    public double calculateDeliveryFee(double orderAmount){
        return strategy.calculateDeliveryFee(orderAmount);
    }
}