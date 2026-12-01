/*
The State Design Pattern is a behavioural design pattern that allows an object to change its 
behaviour when its internal state changes.
The same object behaves differently depending on its current state.

An order can have these states:
1. PLACED
2. CONFIRMED
3. PREPARING
4. OUT_FOR_DELIVERY
5. DELIVERED
6. CANCELLED
Each state allows different operations.

Problem 1: Too many conditional statements
Problem 2: Difficult maintenance
Problem 3: State transition logic is scattered
Problem 4: Violates Open-Closed Principle

Solution: State Design Pattern
Instead of keeping all state-specific behaviour inside the Order class, we create separate classes for each state.
Each state class defines what operations are allowed in that state.

Component	      Responsibility
State interface	  Defines available operations
Concrete State	  Implements behaviour for a particular state
Context	          Maintains the current state and delegates operations
 */

public class StatePatternDemo {

    public static void main(String[] args) {

        OrderContext order = new OrderContext();

        order.confirm();

        order.startPreparing();

        order.dispatch();

        order.deliver();

        // This operation should be rejected
        order.cancel();
    }
}