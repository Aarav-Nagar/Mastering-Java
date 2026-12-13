# Recursion Foundations

This console project demonstrates recursion through small, reusable operations. It calculates factorials, greatest common divisors, and arithmetic sums, then applies the same base-case-and-reduction pattern to reversing text, checking palindromes, and counting vowels.

## Compile and run

From this folder in PowerShell:

```powershell
javac -d out (Get-ChildItem src -Filter *.java | ForEach-Object { $_.FullName })
java -cp out RecursionDemo
```

## Design notes

- `RecursionToolkit` is a non-instantiable utility class, so each method can be tested independently without holding application state.
- Public methods validate their inputs before recursion begins. Their private recursive helpers keep implementation details, such as palindrome indexes, out of the public API.
- The examples prioritize clarity over handling massive inputs. Recursion naturally uses one stack frame per reduction, so iteration would be a better tradeoff for very large values or long text.
