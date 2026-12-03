# Assignment 1 – Student Filtering Using Functional Interfaces

## Objective
Build a student filtering application using Java functional interfaces.

## Implementation

| Interface | Usage |
|---|---|
| Predicate | Checks whether student marks are 50 or above |
| Function | Converts Student objects into display strings |
| Consumer | Prints student information |
| Stream API | Filters and processes student records |

## Sample Output

```text
Passed Students:
ID: 101 | Name: Arun | Marks: 85.0
ID: 103 | Name: Charan | Marks: 72.0
ID: 105 | Name: Ezhil | Marks: 90.0
ID: 106 | Name: Farhan | Marks: 55.0
ID: 108 | Name: Hari | Marks: 67.0
ID: 110 | Name: Jeeva | Marks: 78.0

Total Passed: 6
```

## Execution

```bash
cd assignment-1/src

javac Student.java Assignment1.java

java Assignment1
```

## Learning Outcomes

- Understood functional interfaces.
- Practised Predicate, Function and Consumer.
- Used lambda expressions to reduce boilerplate code.
- Applied Stream API filtering and processing.

## Conclusion

Successfully implemented a student filtering application using Java functional programming concepts.
