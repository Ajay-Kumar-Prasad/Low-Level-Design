# Iterator Design Pattern

**Category:** Behavioral  
**Example:** Traversing a product collection without exposing its internal storage.

## Problem

Suppose an application stores products in a collection. Different parts of the application need to traverse those products. If every caller accesses the collection's internal array or list directly, callers become coupled to its storage structure. Changing the collection later can force changes throughout the codebase.

## Solution

The Iterator pattern provides a separate object that traverses a collection sequentially. The collection exposes an iterator rather than exposing its internal representation.

In this example, `ProductCollection` acts as the aggregate and `ProductIterator` handles traversal.

## Main participants

| Participant | Responsibility |
|---|---|
| `Aggregate<T>` | Declares a method for creating an iterator |
| `ProductCollection` | Stores products and creates a `ProductIterator` |
| `Iterator<T>` | Defines traversal operations such as `hasNext()` and `next()` |
| `ProductIterator` | Maintains traversal state and returns products one at a time |
| Client | Uses the iterator without depending on the collection's storage |

## Example flow

1. The client creates or receives a `ProductCollection`.
2. The client asks the collection for an iterator.
3. The iterator maintains the current position.
4. The client checks `hasNext()` before calling `next()`.
5. Products are returned sequentially without exposing the underlying storage.

## Why this pattern?

- Separates traversal logic from the collection.
- Allows different traversal strategies.
- Reduces coupling between clients and collection internals.
- Gives clients a consistent traversal interface.

## Trade-offs

- Adds iterator types and additional abstractions.
- May be unnecessary when the language's built-in collection iterators already meet the requirement.
- The iterator must define sensible behavior when the collection changes during traversal.

## When to use

Use Iterator when clients need to traverse a collection without knowing how it is stored, or when a collection needs to support multiple traversal strategies.

## Key takeaway

**The collection owns the data; the iterator owns the traversal state.**
