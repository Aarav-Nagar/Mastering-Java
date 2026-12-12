# Day 25: Generic Linked List Library

## What This Program Does

This project implements a reusable singly linked list that can hold any reference type. It supports front/back insertion, indexed insertion and removal, lookup by value, and enhanced `for` loops through `Iterable<T>`.

`GenericLinkedListApp` uses the same collection twice: once for learning-topic strings and once for `ReadingGoal` objects. That contrast makes the benefit of generics concrete: the linked-list implementation is written once while compile-time type checking follows each caller.

## How to Compile and Run

From this project folder in PowerShell:

```powershell
javac -d out (Get-ChildItem src -Filter *.java | ForEach-Object { $_.FullName })
java -cp out GenericLinkedListApp
```

## Design Notes

- `GenericLinkedList<T>` owns the node structure, head/tail references, and size bookkeeping. Keeping pointer logic in one class reduces accidental invariant breaks.
- The list implements `Iterable<T>` so client code can use enhanced `for` loops without exposing nodes or requiring an intermediate array.
- `Objects.equals` provides null-safe value comparison for search and removal, while `ReadingGoal` demonstrates intentional equality for custom objects.
- Operations that need a position validate their indices early. `addLast` is constant time because the list maintains a tail reference; indexed access and middle changes remain linear because this is a singly linked list.
