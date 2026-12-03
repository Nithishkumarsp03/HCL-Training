# Day 14 – Sales Analytics Using Stream API

## Objective
Analyse 1,000 sample orders using Java Stream API and Collectors.

## Features Implemented

| Feature | Implementation |
|---|---|
| Revenue by category | `groupingBy()` + `summingDouble()` |
| Top 3 customers | `sorted()` + `limit()` |
| Order status partition | `partitioningBy()` |
| Average basket size | `averagingInt()` |
| Product list | `flatMap()` + `distinct()` + `joining()` |
| Sales statistics | `summarizingDouble()` |
| Filtering | `filter()` |
| Transformation | `map()` |
| Sequential vs parallel | `stream()` vs `parallelStream()` |

## Stream Operations

**Intermediate operations:** `filter()`, `map()`, `flatMap()`, `sorted()`, `distinct()`, `limit()`.

**Terminal operations:** `collect()`, `count()`, `reduce()`, `forEach()`, `anyMatch()`.

Streams are lazy: intermediate operations execute when a terminal operation triggers the pipeline.

## Parallel Streams

Parallel streams divide work across multiple threads using the common ForkJoinPool.

- Useful for sufficiently large, CPU-intensive workloads.
- Can hurt performance for small datasets or inexpensive operations.
- Avoid shared mutable state.
- Timing depends on hardware and JVM conditions.

## Execution

```bash
cd day-14/src
javac SalesAnalytics.java
java SalesAnalytics
```

## Expected Output

The application displays:
- Revenue grouped by category.
- Top 3 customers by purchase value.
- Completed and pending order counts.
- Average basket size.
- Distinct comma-separated products.
- Sales summary statistics.
- Sequential and parallel execution times.

*Exact values and execution times are generated at runtime.*

## Learning Outcomes

- Applied Stream API operations to business data.
- Used Collectors for grouping, partitioning and summarization.
- Understood stream laziness.
- Compared sequential and parallel processing.
