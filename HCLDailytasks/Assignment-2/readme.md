# Assignment 2 – Student Performance Analysis Using Modern Java

## Objective
Implement student performance analysis using modern Java features.

## Features

| Feature | Implementation |
|---|---|
| Record | Stores student information |
| Stream API | Calculates pass count, highest and average marks |
| Optional | Handles student search safely |
| Text Block | Generates formatted performance report |
| Switch Expression | Maps marks to grades |
| Method Reference | Simplifies stream operations |

## Sample Output

```text
Student Search:
Student[studentId=105, name=Ezhil, marks=90.0]

Student Grades:
Arun : B
Bala : F
Charan : C
David : F
Ezhil : A
Farhan : E
Gokul : F
Hari : D
Imran : F
Jeeva : C

===== STUDENT PERFORMANCE REPORT =====
Total Students : 10
Passed Students: 6
Failed Students: 4
Highest Mark   : 90.00
Average Mark   : 60.90
======================================
```

## Execution

Requires Java 17 or later.

```bash
cd assignment-2/src

javac Student.java Assignment2.java

java Assignment2
```

## Learning Outcomes

- Practised Java records.
- Used Stream API for data aggregation.
- Handled missing values using Optional.
- Created formatted reports using text blocks.
- Used switch expressions for grade classification.
- Applied method references in stream pipelines.

## Conclusion

Successfully implemented a student performance analysis system using modern Java language features.
