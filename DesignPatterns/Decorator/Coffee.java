/*
Coffee Ordering System: A customer orders a basic coffee and want to customize it using available options:
Milk
Caramel
Whipped cream
Extra Espresso shots
We want to add these features dynamically without creating a separate class for every possible combination.
 */

public interface Coffee {
    double getCost();
    String getDescription();
}