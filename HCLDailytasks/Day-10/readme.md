
# Java Memory Management Lab Results

## Experiment 1: StackOverflowError

| Stack Size | Recursion Depth |
|---|---|
| 256k | Record actual result |
| 512k | Record actual result |
| 1m | Record actual result |
| 2m | Record actual result |

Observation: Increasing stack size generally increases recursion depth.

## Experiment 2: OutOfMemoryError

| Configuration | Observation |
|---|---|
| -Xmx64m | OutOfMemoryError |
| Allocated memory | Record actual result |

## Experiment 3: String Performance

| Operation | Execution Time |
|---|---|
| String += | Record actual result |
| StringBuilder | Record actual result |

Observation: StringBuilder is generally faster.

## Experiment 4: Garbage Collection

| Activity | Observation |
|---|---|
| Object allocation | Heap usage increases |
| References cleared | Objects become eligible for GC |
| System.gc() | GC requested |
| -Xlog:gc | GC events displayed |

## Experiment 5: Integer Cache

| Comparison | Result |
|---|---|
| 100 == 100 | true |
| 200 == 200 | false (commonly) |
| 200.equals(200) | true |

## Conclusion

Java memory management uses stack and heap memory.
Garbage collection automatically reclaims eligible objects.
StringBuilder improves repeated string modification.
Integer caching demonstrates why == should not be used
for comparing wrapper object values.
