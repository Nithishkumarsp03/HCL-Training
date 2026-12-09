# Day 16 – Concurrency Essentials

## Topics Covered
- Threads and ExecutorService
- Runnable vs Callable
- Future and Future.get()
- CompletableFuture
- supplyAsync()
- thenApply()
- thenCombine()
- allOf()
- exceptionally()
- Synchronous vs asynchronous execution

## Practical: Price Aggregator

### Problem Statement
Build a price aggregation application that fetches prices from three simulated suppliers. Compare sequential execution, ExecutorService with Callable and Future, and CompletableFuture.

### Implementation

**SupplierService.java**
- Simulates external supplier API calls.
- Uses Thread.sleep() to introduce network-like delays.
- Generates random prices.
- Simulates Supplier-B failure.

**PriceAggregator.java**
- Sequential execution of supplier requests.
- Concurrent execution using ExecutorService and Callable.
- Retrieves results using Future.get().
- Asynchronous execution using CompletableFuture.
- Uses allOf() to wait for all supplier requests.
- Uses thenApply() to transform a price.
- Uses thenCombine() to combine results.
- Uses exceptionally() to handle supplier failures.

### Execution Comparison

| Approach | Expected execution time |
|---|---|
| Sequential | Approximately 3–6 seconds |
| ExecutorService | Approximately 1–2 seconds |
| CompletableFuture | Approximately 1–2 seconds |

Actual timings depend on supplier delays and machine performance.

### Key Learning

- Callable returns a result, whereas Runnable does not.
- Future.get() blocks until a result is available.
- CompletableFuture supports asynchronous task composition.
- allOf() waits for multiple asynchronous tasks.
- exceptionally() provides fallback handling for failed tasks.
- Asynchronous execution is useful for independent I/O operations.

## Technologies
- Java 17
- ExecutorService
- Callable
- Future
- CompletableFuture