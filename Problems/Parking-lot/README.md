# Parking Lot Management System (LLD in Java)

A Low-Level Design implementation of a Parking Lot Management System using **Java and Object-Oriented Design Principles**. The project demonstrates object modeling, SOLID principles, design patterns, modular architecture, and basic concurrency handling through a realistic parking and payment workflow.

## 1. Project Overview

The Parking Lot Management System manages vehicle entry, parking spot allocation, ticket generation, fee calculation, payment processing, and vehicle exit.

The implementation follows an object-oriented, modular design where each component has a clearly defined responsibility.

### Key Features

- Supports multiple vehicle types: Bike, Car, and Truck.
- Supports multiple parking floors and different parking spot types.
- Validates vehicle-to-spot compatibility.
- Provides pluggable parking allocation strategies.
- Generates parking tickets with entry and exit timestamps.
- Calculates parking fees using configurable hourly rates.
- Supports UPI, Card, and Cash payment strategies.
- Maintains payment history.
- Prevents duplicate parking of the same vehicle within a ParkingManager.
- Supports runtime changes to parking allocation strategy.
- Uses synchronization and concurrent collections for basic thread safety.

## 2. Project Structure

```text
Parking-lot/
├── src/
│   ├── Main.java
│   │
│   ├── vehicle/
│   │   ├── Vehicle.java
│   │   ├── VehicleType.java
│   │   ├── Bike.java
│   │   ├── Car.java
│   │   └── Truck.java
│   │
│   └── parking/
│       ├── SpotType.java
│       ├── ParkingRules.java
│       ├── ParkingSpot.java
│       ├── ParkingFloor.java
│       ├── ParkingLot.java
│       ├── TicketStatus.java
│       ├── ParkingTicket.java
│       ├── ParkingStrategy.java
│       ├── LowestFloorFirstStrategy.java
│       ├── NearestSpotStrategy.java
│       ├── ParkingManager.java
│       ├── FeeCalculator.java
│       ├── PaymentStatus.java
│       ├── PaymentMethod.java
│       ├── Payment.java
│       ├── PaymentStrategy.java
│       ├── UPIPaymentStrategy.java
│       ├── CardPaymentStrategy.java
│       ├── CashPaymentStrategy.java
│       └── PaymentService.java
│
└── README.md
```

## 3. System Architecture

![Parking Lot UML Architecture Diagram](<Parking Lot UML Architecture Diagram.png>)
The system is organized into five major modules.

### 3.1 Vehicle Module

Contains the vehicle abstraction and its concrete implementations.

- `Vehicle`: Abstract base class containing license plate and vehicle type.
- `Bike`, `Car`, `Truck`: Concrete vehicle implementations.
- `VehicleType`: Defines supported vehicle categories.

Uses inheritance and polymorphism to represent different vehicle types.

### 3.2 Parking Infrastructure

Represents the physical parking hierarchy.

**ParkingLot → ParkingFloor → ParkingSpot**

- `ParkingLot`: Manages multiple parking floors.
- `ParkingFloor`: Manages parking spots using a Map.
- `ParkingSpot`: Represents an individual spot and tracks its assigned vehicle.
- `SpotType`: Defines BIKE, COMPACT, and LARGE spots.
- `ParkingRules`: Centralizes vehicle-to-spot compatibility validation.

Parking spots use synchronized assignment and removal operations to prevent simultaneous allocation of the same spot.

### 3.3 Parking Allocation Module

Implements the Strategy Design Pattern to make parking allocation interchangeable.

**ParkingStrategy** defines the allocation contract.

Implementations:

- `LowestFloorFirstStrategy`: Selects a suitable spot following floor ordering.
- `NearestSpotStrategy`: Uses deterministic spot-ID ordering within the first suitable floor.

The allocation strategy can be changed at runtime without modifying the parking management workflow.

### 3.4 Ticket and Fee Calculation Module

**ParkingTicket**

Maintains:
- Ticket ID
- Vehicle reference
- Assigned parking spot
- Entry timestamp
- Exit timestamp
- Ticket status

Ticket states:

- `ACTIVE`
- `COMPLETED`
- `CANCELLED`

Parking duration is calculated using Java's `Duration` API.

**FeeCalculator**

- Uses configurable hourly rates.
- Charges for every started hour.
- Applies a minimum charge of one hour.
- Uses `BigDecimal` for monetary calculations.

Pricing logic remains independent of ticket management.

### 3.5 Payment Module

Implements the Strategy Design Pattern for payment processing.

**PaymentStrategy** defines the payment processing contract.

Concrete implementations:

- `UPIPaymentStrategy`
- `CardPaymentStrategy`
- `CashPaymentStrategy`

**PaymentService** is responsible for:

- Creating payment records.
- Invoking the selected payment strategy.
- Maintaining payment history.
- Providing payment lookup and history access.

Payment states:

- `PENDING`
- `SUCCESS`
- `FAILED`

The parking ticket is completed and the parking spot is released only after successful payment.

## 4. UML Class Diagram

The following diagram represents the major classes, inheritance relationships, composition, associations, and strategy implementations.

```mermaid
classDiagram
direction TB

class Vehicle {
    <<abstract>>
    -String licensePlate
    -VehicleType vehicleType
}

class Bike
class Car
class Truck

Vehicle <|-- Bike
Vehicle <|-- Car
Vehicle <|-- Truck

class ParkingLot
class ParkingFloor
class ParkingSpot
class ParkingTicket
class ParkingManager

ParkingLot "1" *-- "1..*" ParkingFloor
ParkingFloor "1" *-- "1..*" ParkingSpot

ParkingTicket --> Vehicle
ParkingTicket --> ParkingSpot

class ParkingStrategy {
    <<interface>>
}

class LowestFloorFirstStrategy
class NearestSpotStrategy

ParkingStrategy <|.. LowestFloorFirstStrategy
ParkingStrategy <|.. NearestSpotStrategy

class PaymentStrategy {
    <<interface>>
}

class UPIPaymentStrategy
class CardPaymentStrategy
class CashPaymentStrategy

PaymentStrategy <|.. UPIPaymentStrategy
PaymentStrategy <|.. CardPaymentStrategy
PaymentStrategy <|.. CashPaymentStrategy

class FeeCalculator
class PaymentService
class Payment

ParkingManager --> ParkingLot
ParkingManager --> ParkingStrategy
ParkingManager --> FeeCalculator
ParkingManager --> PaymentService
PaymentService --> Payment
PaymentService ..> PaymentStrategy
```

## 5. Parking Workflow

### Vehicle Entry

1. A vehicle arrives at the parking entrance.
2. `ParkingManager` validates that the vehicle is not already parked by the manager.
3. The configured `ParkingStrategy` searches for a compatible available spot.
4. `ParkingRules` ensures vehicle-to-spot compatibility.
5. The selected spot is assigned to the vehicle.
6. A new `ParkingTicket` is generated with an ACTIVE status.
7. The ticket is registered in the active ticket collection.

### Vehicle Exit

1. The vehicle presents its parking ticket.
2. `ParkingManager` retrieves the active ticket.
3. `FeeCalculator` calculates the parking fee.
4. `PaymentService` creates a payment record.
5. The selected `PaymentStrategy` processes the payment.
6. If payment succeeds:
   - The ticket is marked COMPLETED.
   - The exit timestamp is recorded.
   - The parking spot is released.
   - The active ticket is removed.
7. If payment fails:
   - The ticket remains ACTIVE.
   - The parking spot remains occupied.
   - The failed payment remains in payment history.

## 6. Design Patterns Used

| Design Pattern | Application |
|---|---|
| Strategy | Parking spot allocation |
| Strategy | Payment processing |

### Strategy Pattern

Used in two independent parts of the system.

**Parking Allocation**

```text
ParkingStrategy
    ├── LowestFloorFirstStrategy
    └── NearestSpotStrategy
```

**Payment Processing**

```text
PaymentStrategy
    ├── UPIPaymentStrategy
    ├── CardPaymentStrategy
    └── CashPaymentStrategy
```

Both implementations follow the Open/Closed Principle by allowing new strategies without changing the central workflow.

## 7. Object-Oriented Principles and SOLID

The implementation demonstrates:

| Principle | Application |
|---|---|
| Encapsulation | Internal state of parking spots and tickets |
| Abstraction | Vehicle, ParkingStrategy, PaymentStrategy |
| Inheritance | Bike, Car, Truck |
| Polymorphism | Interchangeable parking and payment strategies |
| SRP | Separate responsibilities for pricing, payments, tickets, and parking |
| OCP | Extend allocation and payment strategies |
| DIP | Depend on strategy interfaces rather than concrete implementations |

Additional concepts:

- Dependency Injection through constructors.
- Defensive copying of collections.
- Enum-based state and type management.
- `BigDecimal` for monetary calculations.
- `ConcurrentHashMap` and concurrent sets.
- Synchronized parking spot operations.

## 8. Configuration Example

Parking rates are injected into `FeeCalculator` rather than hardcoded.

```java
Map<VehicleType, BigDecimal> rates = Map.of(
    VehicleType.BIKE, new BigDecimal("20.00"),
    VehicleType.CAR, new BigDecimal("40.00"),
    VehicleType.TRUCK, new BigDecimal("80.00")
);

FeeCalculator feeCalculator =
    new FeeCalculator(rates);
```

The rates can be changed without modifying the fee calculation logic.

## 9. How to Run

### Prerequisites

- Java JDK installed.
- Terminal or IDE supporting Java.

### Compile

Navigate to the `src` directory:

```bash
cd src
```

Compile all Java files:

```bash
javac vehicle/*.java parking/*.java Main.java
```

### Execute

```bash
java Main
```

## 10. Sample Execution

The following output demonstrates a successful end-to-end parking and UPI payment workflow.

```text
===== VEHICLE ENTRY =====
Ticket ID: a67ec309-dca7-4464-9d4a-4fba0d3c9ab0
Vehicle: SK01A1000
Assigned Spot: A1
Ticket Status: ACTIVE
Available Spots: 3

===== VEHICLE EXIT =====
Parking fee: ₹40.00
Processing UPI payment...
Vehicle exited successfully.
Payment Method: UPI
Payment Amount: ₹40.00
Payment Status: SUCCESS

===== FINAL STATUS =====
Ticket Status: COMPLETED
Available Spots: 4

===== PAYMENT HISTORY =====
Amount: ₹40.00
Method: UPI
Status: SUCCESS
```

The two-second simulated parking duration results in a ₹40 charge because the system applies a minimum one-hour charge for cars.

## 11. Concurrency and Thread Safety

The implementation includes basic concurrency safeguards:

- `ConcurrentHashMap` for active ticket management.
- Concurrent set for tracking active vehicle license plates.
- Synchronized spot assignment and removal.
- Allocation retry when a selected spot becomes occupied before assignment.

These measures help prevent common race conditions within the in-memory implementation.

However, thread safety of individual operations does not automatically guarantee atomicity of the entire parking and payment workflow.

## 12. Current Limitations and Future Improvements

The current implementation focuses on core LLD concepts and an in-memory workflow.

Potential improvements:

- Add comprehensive unit and integration tests.
- Test concurrent vehicle entry and exit scenarios.
- Introduce idempotency for payment requests.
- Handle uncertain payment gateway outcomes using PROCESSING or UNKNOWN states.
- Add payment reconciliation.
- Implement actual distance-based nearest parking allocation using coordinates.
- Support parking reservations.
- Introduce dynamic pricing.
- Support multiple entrances and exits.
- Add EV charging spots.
- Persist parking and payment information using PostgreSQL.
- Introduce transactional state management and distributed locking for a multi-instance backend.

**Production consideration:** The current implementation is not a distributed or production-grade parking platform. Persistent storage, transaction boundaries, payment reconciliation, and distributed coordination would be required for that evolution.

## 13. Learning Outcomes

Through this project, I practiced:

- Translating real-world requirements into object-oriented models.
- Identifying entities, responsibilities, and class relationships.
- Applying SOLID principles.
- Implementing Strategy Pattern in multiple independent workflows.
- Designing loosely coupled and extensible Java components.
- Managing object lifecycle and state transitions.
- Handling basic concurrency concerns.
- Separating business logic across modular components.
- Understanding the difference between an in-memory LLD implementation and a production backend system.

---

**Project:** Parking Lot Management System  
**Category:** Low-Level Design (LLD)  
**Language:** Java  
**Focus:** OOP, SOLID, Design Patterns, Concurrency, Backend Engineering