# Low-Level Design (LLD) Problems in Java

A structured collection of Low-Level Design (LLD) problems implemented in **Java**, focused on object-oriented design, SOLID principles, design patterns, extensibility, and real-world software engineering practices.

The repository is designed to build practical LLD skills for **Software Development Engineer (SDE-1) interviews** at product-based companies and major technology organizations.

## 🎯 Objectives

- Develop strong object-oriented modeling and design skills.
- Apply SOLID principles to real-world software problems.
- Identify appropriate design patterns and use them effectively.
- Design clean, modular, reusable, and extensible class structures.
- Understand relationships between entities and their responsibilities.
- Handle edge cases, validations, and exceptional scenarios.
- Understand concurrency and thread safety in applicable systems.
- Improve the ability to translate ambiguous requirements into working software designs.

## 📚 Problem Collection

Problems are organized by complexity and the concepts they cover.

### Level 1: Core LLD Problems

| # | Problem | Key Concepts |
|---|---|---|
| 01 | Parking Lot System | OOP, Strategy, Factory, Composition |
| 02 | Tic-Tac-Toe | State, Polymorphism, Game Logic |
| 03 | Library Management System | Entity Relationships, Reservations |
| 04 | Elevator System | Scheduling, State, Concurrency |
| 05 | ATM Machine | State, Transactions, Chain of Responsibility |
| 06 | Vending Machine | State Pattern, Inventory Management |
| 07 | Snake and Ladder | Board Modeling, Game Logic |

### Level 2: Intermediate LLD Problems

| # | Problem | Key Concepts |
|---|---|---|
| 08 | Movie Ticket Booking | Seat Locking, Concurrency |
| 09 | Food Delivery System | Order Lifecycle, Strategy, Observer |
| 10 | Ride Sharing System | Matching, Pricing, State |
| 11 | Splitwise | Expense Splitting, Balance Settlement |
| 12 | Chess Game | Polymorphism, Game Rules |
| 13 | Hotel Management System | Booking, Availability, Billing |
| 14 | Inventory Management System | Stock Reservation, Consistency |

### Level 3: Backend-Oriented LLD Problems

| # | Problem | Key Concepts |
|---|---|---|
| 15 | Logging Framework | Decorator, Chain of Responsibility |
| 16 | Cache System (LRU/LFU) | Data Structures, Eviction Policies |
| 17 | Rate Limiter | Algorithms, Concurrency |
| 18 | Notification System | Observer, Factory, Strategy |
| 19 | Payment Gateway | Strategy, Factory, Idempotency |
| 20 | Task Scheduler | Scheduling, Concurrency |
| 21 | File System | Composite, Tree Structures |
| 22 | In-Memory Key-Value Store | HashMap, TTL, Concurrency |

### Level 4: Advanced LLD Problems

| # | Problem | Key Concepts |
|---|---|---|
| 23 | Online Auction System | Bidding, Concurrency |
| 24 | Meeting Room Scheduler | Scheduling, Conflict Resolution |
| 25 | Digital Wallet | Transactions, Ledger, Consistency |
| 26 | Split Payment System | Payment Orchestration |
| 27 | Car Rental System | Reservation, Pricing |
| 28 | E-commerce Shopping Cart | Cart, Discounts, Checkout |
| 29 | Airline Reservation System | Seat Allocation, Booking Lifecycle |
| 30 | Workflow Engine | State Machines, Extensibility |

## 🏗️ Design Approach

Each problem follows a systematic LLD workflow:

1. **Requirement Analysis** – Identify functional requirements, constraints, actors, and assumptions.
2. **Entity Identification** – Identify the core classes, attributes, and responsibilities.
3. **Relationship Modeling** – Define inheritance, composition, aggregation, and associations.
4. **UML Class Diagram** – Visualize the overall class structure and interactions.
5. **Design Pattern Selection** – Apply appropriate design patterns wherever they solve actual design problems.
6. **Java Implementation** – Implement the system using clean, modular, object-oriented Java code.
7. **Edge Case Handling** – Handle invalid inputs, failures, and exceptional scenarios.
8. **Testing** – Validate core workflows and important edge cases.
9. **Design Discussion** – Evaluate extensibility, SOLID compliance, concurrency, and design trade-offs.

## 📁 Project Structure

Each problem is maintained independently with its implementation, documentation, diagrams, and tests.

```text
LLD-Problems/
│
├── ParkingLot/
│   ├── README.md
│   ├── src/
│   ├── diagrams/
│   └── tests/
│
├── TicTacToe/
│   ├── README.md
│   ├── src/
│   ├── diagrams/
│   └── tests/
│
├── ElevatorSystem/
├── LibraryManagement/
├── ATM/
├── VendingMachine/
├── SnakeAndLadder/
├── MovieBooking/
├── FoodDelivery/
├── RideSharing/
├── Splitwise/
├── Chess/
├── HotelManagement/
├── InventoryManagement/
├── LoggingFramework/
├── CacheSystem/
├── RateLimiter/
├── NotificationSystem/
├── PaymentGateway/
├── TaskScheduler/
├── FileSystem/
├── KeyValueStore/
├── OnlineAuction/
├── MeetingRoomScheduler/
├── DigitalWallet/
├── SplitPayment/
├── CarRental/
├── ECommerceCart/
├── AirlineReservation/
└── WorkflowEngine/
```

## 🧰 Technology Stack

- **Language:** Java
- **Core Concepts:** OOP, SOLID Principles, Design Patterns
- **Design Documentation:** UML Class Diagrams and Sequence Diagrams
- **Testing:** JUnit and Mockito
- **Version Control:** Git and GitHub

## 📌 Implementation Guidelines

Every problem should aim to follow these principles:

- Keep classes focused on a single responsibility.
- Program to interfaces rather than concrete implementations.
- Prefer composition over unnecessary inheritance.
- Encapsulate business logic within appropriate domain objects and services.
- Avoid tightly coupled classes and unnecessary dependencies.
- Use meaningful class, method, and variable names.
- Avoid overengineering and unnecessary design patterns.
- Write testable and maintainable code.
- Consider concurrency wherever multiple operations can modify shared state.

## 📈 Learning Progress

| Level | Problems | Status |
|---|---:|---|
| Level 1 | 7 | Pending |
| Level 2 | 7 | Pending |
| Level 3 | 8 | Pending |
| Level 4 | 8 | Pending |
| **Total** | **30** | **In Progress** |

Individual problem READMEs document the requirements, design decisions, class diagrams, implementation details, and test scenarios.

## 🎓 Learning Goal

The ultimate objective is to become proficient in designing real-world software systems independently, writing clean Java implementations, and confidently discussing architectural decisions during LLD interviews.

**Focus: Understand the problem → Design the solution → Implement cleanly → Test thoroughly → Explain confidently.**