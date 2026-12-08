# Memento Design Pattern

**Category:** Behavioral  
**Example:** Implementing undo functionality in a text editor.

## Problem

A text editor needs to support undo. Before a change is applied, the application must preserve the previous state. Exposing all of the editor's internal fields to a history manager would violate encapsulation and make the editor difficult to change.

## Solution

The Memento pattern captures an object's state in a separate snapshot object. The originator creates and restores snapshots, while a caretaker stores them without inspecting their contents.

In this example, `TextEditor` is the originator, `TextMemento` stores a snapshot, and `History` is the caretaker.

## Main participants

| Participant | Responsibility |
|---|---|
| `TextEditor` | Originator; creates snapshots and restores its state |
| `TextMemento` | Stores the captured editor state |
| `History` | Caretaker; stores snapshots and supplies them when undo is requested |
| Client | Performs edits and requests undo operations |

## Example flow

1. The editor contains some text.
2. Before a change, the client asks the editor to create a memento.
3. `History` stores that memento.
4. The editor is modified.
5. When undo is requested, history supplies the previous memento.
6. The editor restores its state from that snapshot.

## Why this pattern?

- Supports undo, rollback, and checkpoint functionality.
- Preserves encapsulation because the caretaker need not inspect the snapshot.
- Separates state restoration from the history-management policy.

## Trade-offs

- Snapshots can consume substantial memory for large objects.
- Snapshot creation may be expensive.
- The design must define when snapshots are captured and how history is bounded.

## When to use

Use Memento when an object must support restoring previous states without exposing its internal implementation.

## Key takeaway

**The originator creates and restores snapshots; the caretaker stores them without interpreting their contents.**
