# Low-Level Design (LLD) in Java

A structured collection of **Low-Level Design concepts, SOLID principles, and Design Patterns implemented in Java**, focused on writing clean, maintainable, extensible, and reusable object-oriented code.

This repository documents my journey of learning Low-Level Design (LLD) for software engineering interviews and real-world backend development.

The implementations primarily use a **Food Delivery Service (similar to Swiggy/Zomato)** as a running example to understand how object-oriented design principles and design patterns solve practical software engineering problems.

---

## Repository Structure

```text
Low-Level-Design/
│
├── SOLID/
│   ├── SRP/
│   ├── OCP/
│   ├── LSP/
│   ├── ISP/
│   └── DIP/
│
├── DesignPatterns/
│   │
│   ├── Creational/
│   │   ├── SimpleFactory/
│   │   ├── AbstractFactory/
│   │   ├── Builder/
│   │   ├── Prototype/
│   │   └── Singleton/
│   │
│   ├── Structural/
│   │   ├── Adapter/
│   │   ├── Bridge/
│   │   ├── Composite/
│   │   ├── Decorator/
│   │   ├── Facade/
│   │   └── Proxy/
│   │
│   └── Behavioral/
│       ├── ChainOfResponsibility/
│       ├── Command/
│       ├── Iterator/
│       ├── Mediator/
│       ├── Observer/
│       ├── State/
│       ├── Strategy/
│       └── TemplateMethod/
│
└── README.md
```

*The directory names above describe the conceptual organization. Existing implementation paths are maintained in the repository.*

---

# 1. SOLID Principles

The five SOLID principles form the foundation of maintainable object-oriented software design.

| Principle | Description |
|---|---|
| SRP | Single Responsibility Principle |
| OCP | Open/Closed Principle |
| LSP | Liskov Substitution Principle |
| ISP | Interface Segregation Principle |
| DIP | Dependency Inversion Principle |

### Key Concepts Covered

- Separation of responsibilities
- Programming to interfaces
- Abstraction and polymorphism
- Dependency Injection
- Constructor and method injection
- Loose coupling and high cohesion
- Composition over inheritance

**Status:** All five SOLID principles implemented.

---

# 2. Design Patterns

Design patterns are reusable approaches to commonly occurring software design problems.

The repository covers three major categories of design patterns.

## 2.1 Creational Design Patterns

Creational patterns deal with object creation mechanisms, helping make systems independent of how objects are instantiated and configured.

| # | Pattern | Core Idea | Practical Example |
|---|---|---|---|
| 1 | Simple Factory | Centralize object creation | Creating different payment methods |
| 2 | Abstract Factory | Create families of related objects | Creating payment and notification components for different platforms |
| 3 | Builder | Construct complex objects step by step | Creating customized food orders |
| 4 | Prototype | Create objects by cloning existing instances | Duplicating predefined order configurations |
| 5 | Singleton | Ensure a single shared instance | Application configuration or shared service |

![Creational Design Patterns](images/Creational%20Design%20Patterns%20Cheat%20Sheet.png)

### Key Takeaways

- Separate object creation from business logic.
- Avoid tightly coupling clients to concrete implementations.
- Handle complex object construction cleanly.
- Control object instantiation and lifecycle.

**Status:** All five implemented.

*Note: Simple Factory is a commonly used creational idiom, not one of the original 23 GoF design patterns.*

## 2.2 Structural Design Patterns

Structural patterns focus on how classes and objects are composed to build larger, flexible, and maintainable structures.

| # | Pattern | Core Idea | Practical Example |
|---|---|---|---|
| 1 | Adapter | Make incompatible interfaces work together | Integrating third-party payment gateways |
| 2 | Bridge | Separate abstraction from implementation | Supporting multiple notification types and delivery channels |
| 3 | Composite | Represent hierarchical structures as trees | Restaurant menus with categories and individual food items |
| 4 | Decorator | Dynamically add responsibilities to objects | Adding extra services or charges to food orders |
| 5 | Facade | Provide a simplified interface to complex subsystems | Simplifying the complete order placement workflow |
| 6 | Proxy | Control access to another object | Controlling access to payment or delivery services |

![Structural Design Patterns](images/Structural%20Design%20Patterns%20Cheat%20Sheet.png)

### Key Takeaways

- Prefer composition when extending object functionality.
- Reduce dependencies between complex subsystems.
- Create flexible object structures.
- Control access and simplify interactions between components.

**Status:** All six implemented.

## 2.3 Behavioral Design Patterns

Behavioral patterns focus on communication, responsibility distribution, and interaction between objects.

| # | Pattern | Core Idea | Practical Example |
|---|---|---|---|
| 1 | Chain of Responsibility | Pass requests through a chain of handlers | Order validation and approval pipeline |
| 2 | Command | Encapsulate requests as objects | Placing, cancelling, and updating orders |
| 3 | Iterator | Traverse collections without exposing internal structure | Traversing restaurant menus |
| 4 | Mediator | Centralize communication between components | Coordinating communication between order, payment, and delivery services |
| 5 | Observer | Notify multiple observers about state changes | Sending order status notifications |
| 6 | State | Change object behaviour based on its current state | Managing order lifecycle transitions |
| 7 | Strategy | Encapsulate interchangeable algorithms | Payment processing and pricing strategies |
| 8 | Template Method | Define an algorithm skeleton while allowing subclasses to customize specific steps | Different order processing workflows |

![Behavioral Design Patterns](images/Behavioral%20Design%20Patterns%20Cheat%20Sheet.png)

### Key Takeaways

- Reduce direct dependencies between interacting objects.
- Encapsulate changing behaviour.
- Make workflows extensible.
- Manage state transitions and event-driven communication.
- Separate algorithms from the objects that use them.

**Status:** All eight implemented.

---

# 3. Practical Examples

The primary running example throughout the repository is a Food Delivery Service.

Some of the scenarios explored include:

| Scenario | Design Pattern |
|---|---|
| Processing payments using different payment methods | Strategy |
| Notifying customers about order status changes | Observer |
| Adding additional services to an order | Decorator |
| Creating payment objects | Simple Factory |
| Creating related families of services | Abstract Factory |
| Managing order lifecycle transitions | State |
| Integrating third-party payment gateways | Adapter |
| Simplifying order placement workflows | Facade |
| Encapsulating order operations | Command |
| Validating requests through multiple handlers | Chain of Responsibility |
| Controlling access to services | Proxy |
| Constructing complex orders | Builder |
| Cloning existing configurations | Prototype |
| Coordinating communication between components | Mediator |
| Traversing restaurant menus | Iterator |
| Separating notification abstractions from delivery mechanisms | Bridge |
| Representing nested menu categories | Composite |
| Defining reusable order processing workflows | Template Method |

These implementations demonstrate how design patterns address practical software engineering requirements rather than learning definitions in isolation.

---

# 4. Learning Approach

Each important concept follows a structured learning approach:

1. Understand the real-world problem.
2. Identify the limitations of a basic implementation.
3. Understand the core idea behind the design principle or pattern.
4. Identify the participating classes and their responsibilities.
5. Implement the solution using Java.
6. Visualize class relationships through UML diagrams.
7. Trace the execution flow.
8. Compare similar design patterns.
9. Explore industry applications and interview questions.
10. Practice through coding exercises.

The focus is on understanding **why a pattern is needed, when to use it, and what trade-offs it introduces**, rather than simply memorizing its structure.

---

# 5. Technologies and Concepts

| Category | Technologies / Concepts |
|---|---|
| Programming Language | Java |
| Programming Paradigm | Object-Oriented Programming |
| Design Principles | SOLID |
| Design Patterns | Creational, Structural, Behavioral |
| Core Concepts | Abstraction, Encapsulation, Inheritance, Polymorphism |
| Development Tools | IntelliJ IDEA, VS Code |
| Version Control | Git and GitHub |
| Design Documentation | UML Class Diagrams |

---

# 6. Learning Goals

- Develop a strong understanding of object-oriented design.
- Write clean, modular, and maintainable Java code.
- Understand when and why to use specific design patterns.
- Improve Low-Level Design interview problem-solving skills.
- Apply SOLID principles and design patterns to real-world backend systems.
- Understand object relationships, dependencies, and communication.
- Build complete LLD projects based on practical software engineering scenarios.

---

# 7. Progress Tracker

### SOLID Principles

- [x] Single Responsibility Principle
- [x] Open/Closed Principle
- [x] Liskov Substitution Principle
- [x] Interface Segregation Principle
- [x] Dependency Inversion Principle

### Creational Patterns

- [x] Simple Factory
- [x] Abstract Factory
- [x] Builder
- [x] Prototype
- [x] Singleton

### Structural Patterns

- [x] Adapter
- [x] Bridge
- [x] Composite
- [x] Decorator
- [x] Facade
- [x] Proxy

### Behavioral Patterns

- [x] Chain of Responsibility
- [x] Command
- [x] Iterator
- [x] Mediator
- [x] Observer
- [x] State
- [x] Strategy
- [x] Template Method

---

# 8. Future Work

After establishing a foundation in SOLID principles and design patterns, the repository will expand towards complete Low-Level Design problems.

### Planned LLD Projects

- [ ] Parking Lot System
- [ ] Elevator System
- [ ] Food Delivery System
- [ ] Library Management System
- [ ] Splitwise
- [ ] Movie Ticket Booking System
- [ ] Notification System

### Future Areas of Exploration

- Object-oriented analysis and design
- UML class and sequence diagrams
- Class relationships and object collaboration
- Concurrency and thread safety
- Database schema design
- Extensible API and service design
- Design trade-offs and scalability considerations
- Common LLD interview problems

The focus will be on combining object-oriented principles, design patterns, and practical software engineering decisions to design complete, extensible systems.

---

**Learning by designing, implementing, and improving.**