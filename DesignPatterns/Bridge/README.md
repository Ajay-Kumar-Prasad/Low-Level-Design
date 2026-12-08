# Bridge Design Pattern

**Category:** Structural  
**Example:** Supporting multiple remote controls and multiple device types.

## Problem

Imagine an application with different remote controls, such as a basic remote and an advanced remote, that must work with different devices, such as TVs and radios.

Using inheritance for every combination can cause a class explosion: `BasicTVRemote`, `BasicRadioRemote`, `AdvancedTVRemote`, `AdvancedRadioRemote`, and so on. Adding another remote type or device multiplies the number of combinations.

## Solution

The Bridge pattern separates an abstraction from its implementation so both can vary independently.

In this example, `RemoteControl` is the abstraction and holds a `Device` reference. `TV` and `Radio` implement `Device`. `AdvancedRemote` extends the remote abstraction with additional controls.

## Main participants

| Participant | Responsibility |
|---|---|
| `Device` | Implementor interface for device operations |
| `TV`, `Radio` | Concrete implementors |
| `RemoteControl` | Abstraction that delegates device operations |
| `AdvancedRemote` | Refined abstraction with extended behavior |
| Client | Combines a remote abstraction with a device implementation |

## Example flow

1. The client creates a device, such as a `TV`.
2. The client passes that device to a `RemoteControl`.
3. The remote receives commands such as power or volume changes.
4. The remote delegates the actual device operation through the `Device` interface.
5. The same remote abstraction can work with another device implementation.

## Why this pattern?

- Prevents class explosion caused by combining independent dimensions through inheritance.
- Lets abstraction and implementation evolve independently.
- Uses composition and delegation to connect the two sides.

## Trade-offs

- Introduces additional interfaces and indirection.
- Can be excessive for a small design with only one stable implementation.
- Requires identifying the independent dimensions correctly.

## When to use

Use Bridge when an abstraction and its implementation should vary independently, especially when inheritance would create many combinations.

## Key takeaway

**Bridge separates two dimensions of variation and connects them through composition.**
