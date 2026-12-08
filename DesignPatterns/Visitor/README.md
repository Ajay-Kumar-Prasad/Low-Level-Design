# Visitor Design Pattern

**Category:** Behavioral  
**Example:** Applying different operations to full-time and contract employees.

## Problem

Suppose an employee-management system has different employee types, such as full-time and contract employees. The system needs to perform several operations on them, such as calculating salary costs and generating reports.

If every new operation is added directly to every employee class, those classes accumulate responsibilities and must keep changing.

## Solution

The Visitor pattern separates operations from the object structure on which they operate. A visitor defines an operation for each concrete element type. Each element accepts a visitor and dispatches itself to the matching visit method.

In this example, `Employee` defines `accept(EmployeeVisitor)`. Concrete employee types implement `accept()`, while visitors such as `SalaryVisitor` and `ReportVisitor` contain operations.

## Main participants

| Participant | Responsibility |
|---|---|
| `Employee` | Element interface declaring `accept()` |
| `FullTimeEmployee`, `ContractEmployee` | Concrete elements that dispatch to the visitor |
| `EmployeeVisitor` | Visitor interface with an overload for each concrete element |
| `SalaryVisitor`, `ReportVisitor` | Concrete visitors implementing different operations |
| Object structure / client | Holds employees and applies visitors to them |

## Example flow: double dispatch

1. The client creates a visitor, such as `SalaryVisitor`.
2. The client calls `employee.accept(visitor)`.
3. Runtime dispatch selects the concrete employee's `accept()` implementation.
4. That implementation calls the matching overloaded method, such as `visitor.visit(this)`.
5. The concrete visitor performs the operation for that employee type.

This is commonly explained as **double dispatch**: the selected behavior depends on both the concrete element type and the concrete visitor type.

## Why this pattern?

- Adds new operations without modifying every element class.
- Keeps related operations together in visitor classes.
- Makes operations over a stable object structure easier to organize.

## Trade-offs

- Adding a new element type requires updating the visitor interface and its concrete visitors.
- Visitors may need access to element data, which can complicate encapsulation.
- The pattern can be excessive when there are few operations or the object structure changes frequently.

## When to use

Use Visitor when the element types are relatively stable but new operations over those types are added frequently.

## Key takeaway

**Visitor makes it easy to add operations to a stable object structure, but harder to add new element types.**
