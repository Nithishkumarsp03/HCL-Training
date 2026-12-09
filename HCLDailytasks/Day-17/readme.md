# Day 17 – Modern Java Features

## Overview

This assignment explores modern Java features introduced across Java 8–21, with a practical focus on records, sealed interfaces, pattern matching, switch expressions, text blocks, immutable collections, and String methods.

## Topics Covered

- **Records:** Compact constructors, automatic methods, and validation.
- **Sealed interfaces:** Restricting permitted implementations using `permits`.
- **Pattern matching:** Extracting record values in switch cases.
- **Switch expressions:** Returning values directly from switch branches.
- **Text blocks:** Creating readable multiline strings.
- **var:** Local variable type inference.
- **Immutable collections:** `List.of()`, `Set.of()`, and `Map.of()`.
- **String methods:** `strip()`, `isBlank()`, `lines()`, and `repeat()`.

## Practical – Shape & Invoice Lab

### Shape Area Calculator

Created a sealed `Shape` interface with three permitted record implementations:

- Circle
- Rectangle
- Triangle

Each record validates its dimensions using a compact constructor.

An exhaustive pattern-matching switch expression calculates the area of each shape.

### Invoice Email Template

Used a Java text block to create a readable invoice email. The `formatted()` method inserts customer and invoice details.

### Immutable Collections

Demonstrated:

- `List.of()` for product names.
- `Set.of()` for categories.
- `Map.of()` for product prices.

Attempted to modify a `List.of()` collection and handled the resulting `UnsupportedOperationException`.

### String Processing

Used:

- `strip()` to remove leading and trailing whitespace.
- `isBlank()` to detect empty or whitespace-only input.
- `lines()` to process a multiline invoice.
- `repeat()` to print a separator.

## Requirements

- JDK 21 or later.
- IntelliJ IDEA, Eclipse, or another Java IDE.
- Basic knowledge of Java records and interfaces.

**Note:** Pattern matching for `switch` became a permanent Java feature in Java 21. The complete practical therefore targets Java 21.

## Run the Application

From the `day-17/src` directory:

```bash
javac *.java
java Main
```

## Expected Learning Outcome

After completing this assignment, you should be able to use modern Java language features to write concise, readable, validated, and maintainable code.