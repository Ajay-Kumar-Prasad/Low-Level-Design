# Flyweight Design Pattern

**Category:** Structural  
**Example:** Efficiently representing repeated character styles in a text editor.

## Problem

A text editor may contain thousands or millions of characters. If every character object stores repeated data such as font, size, and color, memory usage can become unnecessarily high.

## Solution

The Flyweight pattern shares reusable objects that contain common, intrinsic state. Context-specific, extrinsic state is supplied from outside when needed.

In this example, `CharacterStyle` represents shared formatting data and `CharacterFactory` reuses styles. Character positions are stored separately as extrinsic state.

## Main participants

| Participant | Responsibility |
|---|---|
| `CharacterStyle` | Flyweight containing shared intrinsic state |
| `CharacterFactory` | Creates or reuses flyweight instances |
| Client / text document | Stores context-specific state and supplies it when rendering |

## Intrinsic vs extrinsic state

| State type | Example | Stored where? |
|---|---|---|
| Intrinsic | Character, font, size, color | Shared flyweight |
| Extrinsic | X/Y position, line number, document location | Outside the flyweight |

## Example flow

1. The document needs a style for a character.
2. It asks `CharacterFactory` for that style.
3. The factory returns an existing matching style or creates one.
4. The document stores the character's position separately.
5. Many characters can reuse the same style object.

## Why this pattern?

- Reduces memory consumption when many objects share common state.
- Avoids repeatedly allocating identical data.
- Centralizes flyweight creation and reuse.

## Trade-offs

- Separating intrinsic and extrinsic state adds design complexity.
- Shared flyweights should generally be immutable or carefully managed.
- The pattern is less useful when objects do not share much state.

## When to use

Use Flyweight when an application creates a very large number of similar objects and memory usage is a concern.

## Flyweight vs Object Pool

Flyweight shares objects because their intrinsic state is equivalent. An object pool reuses objects that are temporarily checked out and returned, often because creation is expensive.

## Key takeaway

**Share common intrinsic state; keep context-specific extrinsic state outside the flyweight.**
