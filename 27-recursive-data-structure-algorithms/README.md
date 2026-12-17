# Recursive Data Structure Algorithms

This console project applies recursion to two kinds of structures: integer arrays and a small custom singly linked list. The array utility calculates a sum and maximum, searches for a value, and checks order. The linked list recursively appends, counts, searches, finds an index, prints, and reverses its nodes.

## Compile and run

From this folder in PowerShell:

```powershell
javac -d out (Get-ChildItem src -Filter *.java | ForEach-Object { $_.FullName })
java -cp out RecursiveStructuresApp
```

## Design notes

- `RecursiveArrayAlgorithms` keeps each public method small and validates inputs at the boundary; helpers carry the current index through the recursive calls.
- `RecursiveLinkedList<T>` owns its node type, so the recursive algorithms reveal the structure instead of relying on a library collection.
- Recursion makes each base case and reduction explicit, but it also consumes a stack frame per element. Iterative implementations would be safer for very large arrays or lists.
