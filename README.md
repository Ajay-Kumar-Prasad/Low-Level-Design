# Low-Level Design (LLD) in Java

A structured collection of **Low-Level Design concepts, SOLID principles, and Design Patterns implemented in Java**, focused on writing clean, maintainable, extensible, and reusable object-oriented code.

This repository documents my journey of learning Low-Level Design (LLD) for software engineering interviews and real-world backend development.

The examples are primarily based on a **Food Delivery Service (similar to Swiggy/Zomato)** to understand how design principles and patterns solve practical software engineering problems.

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
│   ├── Strategy/
│   ├── Observer/
│   ├── Decorator/
│   ├── SimpleFactory/
│   ├── AbstractFactory/
│   ├── Singleton/
│   ├── ChainOfResponsibility/
│   ├── Proxy/
│   ├── Builder/
│   ├── State/
│   ├── Adapter/
│   ├── Facade/
│   ├── Command/
│   ├── TemplateMethod/
│   ├── Composite/
│   ├── Bridge/
│   ├── Mediator/
│   ├── Iterator/
│   └── Prototype/
│
└── README.md
```

*The repository will evolve as more concepts and implementations are added.*

## 1. SOLID Principles

The five SOLID principles form the foundation of maintainable object-oriented software design.

| Principle | Description | Status |
|---|---|---|
| SRP | Single Responsibility Principle | Completed |
| OCP | Open/Closed Principle | Completed |
| LSP | Liskov Substitution Principle | Completed |
| ISP | Interface Segregation Principle | Completed |
| DIP | Dependency Inversion Principle | Completed |

### Key Concepts Covered

- Separation of responsibilities
- Programming to interfaces
- Abstraction and polymorphism
- Dependency Injection
- Constructor and method injection
- Loose coupling and high cohesion

## 2. Design Patterns

Design patterns provide reusable solutions to commonly occurring software design problems.

### Completed Patterns

| # | Design Pattern | Core Concept |
|---|---|---|
| 1 | Strategy | Encapsulate interchangeable algorithms |
| 2 | Observer | Notify multiple observers about state changes |
| 3 | Decorator | Dynamically add responsibilities to objects |
| 4 | Simple Factory | Centralize object creation |
| 5 | Abstract Factory | Create families of related objects |
| 6 | Singleton | Ensure a single shared instance |
| 7 | Chain of Responsibility | Pass requests through a chain of handlers |
| 8 | Proxy | Control access to another object |
| 9 | Builder | Construct complex objects step by step |
| 10 | State | Change object behaviour based on its current state |
| 11 | Adapter | Make incompatible interfaces work together |

### Upcoming Patterns

| Design Pattern | Core Concept |
|---|---|
| Facade | Simplify interactions with complex subsystems |
| Command | Encapsulate requests as objects |
| Template Method | Define reusable algorithm structures |
| Composite | Represent hierarchical structures as trees |
| Bridge | Separate abstraction from implementation |
| Mediator | Centralize communication between components |
| Iterator | Traverse collections without exposing internal structure |
| Prototype | Create objects by cloning existing instances |

*Upcoming patterns will be prioritized based on their practical relevance in real-world applications and LLD interviews.*

## 3. Practical Examples

The primary running example throughout the repository is a Food Delivery Service.

Some of the scenarios explored include:

- Payment processing using different payment strategies.
- Order status notifications using Observer.
- Adding additional order services using Decorator.
- Creating payment objects using Factory patterns.
- Managing order lifecycle transitions using State.
- Integrating third-party payment gateways using Adapter.

These examples demonstrate how design patterns can be applied to real application requirements rather than learning definitions in isolation.

## 4. Learning Approach

Each important concept is studied using the following approach:

1. Understand the real-world problem.
2. Identify the limitations of a basic implementation.
3. Apply the relevant design principle or pattern.
4. Implement the solution in Java.
5. Understand class relationships and UML diagrams.
6. Trace the execution flow.
7. Compare similar design patterns.
8. Explore industry applications and interview questions.
9. Practice through coding exercises.

## 5. Technologies

- **Language:** Java
- **Core Concepts:** Object-Oriented Programming (OOP)
- **Design Principles:** SOLID
- **Design Patterns:** Gang of Four (GoF)
- **Tools:** IntelliJ IDEA / VS Code, Git, GitHub

## 6. Goals

- Develop a strong understanding of object-oriented design.
- Write clean, modular, and maintainable Java code.
- Understand when and why to use specific design patterns.
- Improve LLD interview problem-solving skills.
- Apply SOLID principles and design patterns to real-world backend systems.
- Build complete LLD projects based on practical software engineering scenarios.

## 7. Progress

- [x] SOLID Principles
- [x] Strategy Pattern
- [x] Observer Pattern
- [x] Decorator Pattern
- [x] Simple Factory Pattern
- [x] Abstract Factory Pattern
- [x] Singleton Pattern
- [x] Chain of Responsibility Pattern
- [x] Proxy Pattern
- [x] Builder Pattern
- [x] State Pattern
- [x] Adapter Pattern
- [ ] Facade Pattern
- [ ] Command Pattern
- [ ] Template Method Pattern
- [ ] Composite Pattern
- [ ] Bridge Pattern
- [ ] Mediator Pattern
- [ ] Iterator Pattern
- [ ] Prototype Pattern

## 8. Future Work

After covering the essential design patterns, this repository will expand to complete Low-Level Design problems, including:

- Parking Lot System
- Elevator System
- Food Delivery System
- Library Management System
- Splitwise
- Movie Ticket Booking System
- Notification System

The focus will be on combining object-oriented principles, design patterns, and practical software design decisions.

---

**Learning by designing, implementing, and improving.**

