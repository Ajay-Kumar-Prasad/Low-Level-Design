# Mediator Design Pattern

**Category:** Behavioral  
**Example:** A chat room coordinating communication between users.

## Problem

In a chat application, users need to send messages to one another. If every user object directly references every other user, the number of dependencies grows as users are added. Each participant becomes tightly coupled to the others.

## Solution

The Mediator pattern introduces a central object that coordinates communication between colleagues. Users send messages to the mediator, and the mediator decides how to distribute them.

In this example, `ChatRoom` is the mediator and `ChatUser` objects are colleagues.

## Main participants

| Participant | Responsibility |
|---|---|
| `ChatMediator` | Declares the communication operations |
| `ChatRoom` | Implements message coordination and distribution |
| `User` | Base colleague abstraction that holds a mediator reference |
| `ChatUser` | Concrete user that sends and receives messages |
| Client | Creates the mediator and registers users |

## Example flow

1. The client creates a `ChatRoom`.
2. Users are created with a reference to the mediator.
3. A user sends a message through the mediator.
4. The mediator identifies the recipients and forwards the message.
5. Recipients receive the message without the sender directly calling them.

## Why this pattern?

- Reduces direct dependencies between colleagues.
- Centralizes coordination logic.
- Makes it easier to change communication rules.
- Keeps individual user classes focused on user behavior.

## Trade-offs

- The mediator can become a large, overly complex class.
- Centralizing too much behavior can create a maintenance bottleneck.
- The mediator itself can become a dependency shared by many objects.

## When to use

Use Mediator when many objects communicate in complex ways and direct references between them would create a web of dependencies.

## Key takeaway

**Colleagues communicate through the mediator instead of communicating directly with one another.**
