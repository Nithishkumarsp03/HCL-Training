# HCLTech GET – Assessment Notes (Days 1–11)

**Purpose:** Preparation and revision for technical assessments, coding tests, and interviews.

---

## Table of Contents

1. [Day 1–4: Core Java Fundamentals](#day-1-4-core-java-fundamentals)
2. [Day 5: Inheritance and Polymorphism](#day-5-inheritance-and-polymorphism)
3. [Day 6: Exception Handling](#day-6-exception-handling)
4. [Day 7: Collections Framework](#day-7-collections-framework)
5. [Day 8: Map and Object Comparison](#day-8-map-and-object-comparison)
6. [Day 9: Generics and Resource Management](#day-9-generics-and-resource-management)
7. [Day 10: Java Memory Management](#day-10-java-memory-management)
8. [Day 11: AI-Assisted Coding and Code Review](#day-11-ai-assisted-coding-and-code-review)

---

# Day 1–4: Core Java Fundamentals

> Detailed day-wise topics for Days 1–4 need to be added from the original study schedule.

Use this section to document:
- Java fundamentals and syntax
- Variables, data types, and operators
- Conditional statements and loops
- Methods, arrays, and strings
- Classes and objects

---

# Day 5: Inheritance and Polymorphism

## 1. Inheritance

Inheritance allows one class to acquire the properties and methods of another class using the `extends` keyword.

### Types of inheritance

1. Single inheritance
2. Multilevel inheritance
3. Hierarchical inheritance
4. Multiple inheritance through interfaces

### Example

```java
class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.sound();
        dog.bark();
    }
}
```

## 2. Polymorphism

Polymorphism means one entity can have multiple behaviours.

### Types

| Compile-time polymorphism | Runtime polymorphism |
|---|---|
| Method overloading | Method overriding |
| Resolved during compilation | Resolved at runtime |
| Different parameter lists | Same method signature in subclass |

### Method Overloading

```java
class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}
```

### Method Overriding

```java
class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}
```

## 3. Abstract Classes and Interfaces

- An abstract class cannot be instantiated directly.
- It can contain abstract and concrete methods.
- An interface defines a contract for implementing classes.
- A class can implement multiple interfaces.
- A class can extend only one class.

## 4. Important Assessment Questions

1. What is inheritance?
2. Explain the types of inheritance in Java.
3. Difference between method overloading and overriding?
4. Can constructors be overridden?
5. What is runtime polymorphism?
6. Difference between abstract class and interface?
7. Does Java support multiple inheritance?

---

# Day 6: Exception Handling

## 1. What is an Exception?

An exception is an unwanted event that interrupts the normal execution of a program.

## 2. Exception Hierarchy

```text
Throwable
 ├── Error
 └── Exception
      ├── IOException
      ├── SQLException
      └── RuntimeException
           ├── NullPointerException
           ├── ArithmeticException
           └── ArrayIndexOutOfBoundsException
```

## 3. Types of Exceptions

| Checked Exception | Unchecked Exception |
|---|---|
| Checked at compile time | Occurs at runtime |
| Must be handled or declared | Handling is not compulsory |
| IOException | NullPointerException |
| SQLException | ArithmeticException |

## 4. Exception Handling Keywords

| Keyword | Purpose |
|---|---|
| try | Contains risky code |
| catch | Handles exceptions |
| finally | Executes cleanup code |
| throw | Explicitly throws an exception |
| throws | Declares possible exceptions |

### Example

```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        } finally {
            System.out.println("Execution completed");
        }
    }
}
```

## 5. Custom Exceptions

Custom exceptions are user-defined exceptions created by extending `Exception` or `RuntimeException`.

```java
class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}
```

## 6. Exception Chaining

Exception chaining preserves the original cause of an exception.

```java
try {
    throw new RuntimeException(
        "Processing failed",
        new ArithmeticException("Invalid calculation")
    );
} catch (RuntimeException e) {
    System.out.println(e.getMessage());
    System.out.println(e.getCause());
}
```

## 7. Important Assessment Questions

1. Difference between checked and unchecked exceptions?
2. Difference between `throw` and `throws`?
3. Can we use multiple catch blocks?
4. Does the finally block always execute?
5. What is exception chaining?
6. How do you create a custom exception?
7. Difference between Error and Exception?

---

# Day 7: Collections Framework

## 1. What is the Collections Framework?

The Java Collections Framework provides classes and interfaces to store, manage, and manipulate groups of objects.

## 2. Collections Hierarchy

```text
Iterable
   |
Collection
   |
   ├── List
   │    ├── ArrayList
   │    ├── LinkedList
   │    └── Vector
   |
   ├── Set
   │    ├── HashSet
   │    ├── LinkedHashSet
   │    └── TreeSet
   |
   └── Queue
        ├── PriorityQueue
        └── LinkedList
```

**Note:** `Map` is part of the Collections Framework but does not extend the `Collection` interface.

## 3. List

- Maintains insertion order.
- Allows duplicate elements.
- Supports index-based access.

```java
import java.util.*;

class Main {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();

        names.add("John");
        names.add("David");
        names.add("John");

        System.out.println(names);
    }
}
```

## 4. Set

- Does not allow duplicate elements.
- `HashSet` does not guarantee iteration order.
- `LinkedHashSet` maintains insertion order.
- `TreeSet` stores elements in sorted order.

```java
Set<Integer> numbers = new HashSet<>();

numbers.add(10);
numbers.add(20);
numbers.add(10);

System.out.println(numbers);
```

## 5. Queue

Queue generally follows FIFO (First In, First Out).

```java
Queue<Integer> queue = new LinkedList<>();

queue.offer(10);
queue.offer(20);

System.out.println(queue.poll());
System.out.println(queue.peek());
```

| Method | Purpose |
|---|---|
| offer() | Inserts an element |
| poll() | Removes and returns the head |
| peek() | Returns the head without removing |

## 6. Important Assessment Questions

1. Difference between List, Set, and Queue?
2. Difference between ArrayList and LinkedList?
3. Difference between HashSet and TreeSet?
4. Does HashSet allow duplicates?
5. What is FIFO?
6. Difference between `poll()` and `peek()`?

---

# Day 8: Map and Object Comparison

## 1. Map Interface

Map stores data as key-value pairs.

- Keys must be unique.
- Values can be duplicated.
- A key maps to one value at a time.

### Common Implementations

| Implementation | Characteristics |
|---|---|
| HashMap | No guaranteed iteration order |
| LinkedHashMap | Maintains insertion order |
| TreeMap | Maintains sorted key order |
| Hashtable | Synchronized; does not allow null keys or values |

### Example

```java
Map<Integer, String> employees = new HashMap<>();

employees.put(101, "John");
employees.put(102, "David");

System.out.println(employees.get(101));
System.out.println(employees.containsKey(102));
```

## 2. Map.merge()

`merge()` combines a new value with an existing value using a function.

```java
Map<String, Integer> count = new HashMap<>();

count.merge("IT", 1, Integer::sum);
count.merge("IT", 1, Integer::sum);

System.out.println(count);
```

Output:

```text
{IT=2}
```

## 3. TreeMap

TreeMap stores entries sorted by keys.

```java
Map<Integer, String> map = new TreeMap<>();

map.put(30, "C");
map.put(10, "A");
map.put(20, "B");

System.out.println(map);
```

## 4. Comparable and Comparator

| Comparable | Comparator |
|---|---|
| Defines natural ordering | Defines custom ordering |
| Uses `compareTo()` | Uses `compare()` |
| Implemented by the class | Can be implemented separately |

### Comparable Example

```java
class Employee implements Comparable<Employee> {
    int salary;

    Employee(int salary) {
        this.salary = salary;
    }

    public int compareTo(Employee e) {
        return Integer.compare(this.salary, e.salary);
    }
}
```

### Comparator Example

```java
Comparator<Employee> bySalary =
    (a, b) -> Integer.compare(b.salary, a.salary);
```

## 5. equals() and hashCode()

- `equals()` compares object equality.
- `hashCode()` returns an integer hash value.
- Equal objects must have equal hash codes.
- Override both when defining equality for objects stored in hash-based collections.

## 6. Important Assessment Questions

1. Difference between HashMap and TreeMap?
2. Can HashMap contain null keys?
3. Difference between Comparable and Comparator?
4. Why should equals() and hashCode() be overridden together?
5. What is the purpose of Map.merge()?
6. How do you sort employees by salary?
7. How does HashMap identify keys?

---

# Day 9: Generics and Resource Management

## 1. Generics

Generics allow classes, interfaces, and methods to work with different data types while maintaining compile-time type safety.

### Generic Class

```java
class Box<T> {
    private T value;

    void set(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}
```

Usage:

```java
Box<Integer> box = new Box<>();

box.set(100);
System.out.println(box.get());
```

## 2. Generic Methods

```java
class Utility {
    public static <T> void display(T value) {
        System.out.println(value);
    }
}
```

## 3. Bounded Type Parameters

Restricts the types that can be used as generic arguments.

```java
class Calculator<T extends Number> {
    T value;

    Calculator(T value) {
        this.value = value;
    }
}
```

## 4. Wildcards

| Wildcard | Meaning |
|---|---|
| `<?>` | Any type |
| `<? extends Number>` | Number or its subclasses |
| `<? super Integer>` | Integer or its supertypes |

### PECS Principle

**Producer Extends, Consumer Super**

- Use `extends` when reading/producing values.
- Use `super` when writing/consuming values.

## 5. Type Erasure

Java implements generics using type erasure. Generic type information is mostly removed during compilation.

## 6. Try-with-Resources

Automatically closes resources that implement `AutoCloseable` or `Closeable`.

```java
try (Scanner scanner = new Scanner(System.in)) {
    System.out.println(scanner.nextLine());
}
```

## 7. Important Assessment Questions

1. What are generics?
2. What is the advantage of generics?
3. What is type erasure?
4. Explain bounded type parameters.
5. Difference between `? extends` and `? super`?
6. Explain PECS.
7. What is AutoCloseable?
8. What is try-with-resources?

---

# Day 10: Java Memory Management

## 1. JVM Memory Areas

| Memory Area | Purpose |
|---|---|
| Stack | Stores method calls and local variables |
| Heap | Stores objects and arrays |
| Method Area | Stores class-level information |
| PC Register | Tracks the current JVM instruction per thread |
| Native Method Stack | Supports native method execution |

## 2. Stack vs Heap

| Stack | Heap |
|---|---|
| Stores method frames and local variables | Stores objects and arrays |
| Per-thread | Shared across threads |
| Automatically managed as methods return | Managed by garbage collector |
| StackOverflowError can occur | OutOfMemoryError can occur |

## 3. Garbage Collection

Garbage Collection automatically reclaims heap memory occupied by objects that are no longer reachable.

### Object Reachability

An object becomes eligible for garbage collection when it is no longer reachable from GC roots.

```java
class Main {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java");

        sb = null;

        // The original object may now be eligible for GC.
    }
}
```

## 4. Garbage Collection Generations

- Young Generation: Newly allocated objects.
- Old Generation: Objects that survive multiple collection cycles.
- Metaspace: Stores class metadata outside the Java heap.

## 5. Common Memory Problems

| Problem | Meaning |
|---|---|
| Memory leak | Unwanted references prevent objects from being collected |
| StackOverflowError | Stack space is exhausted |
| OutOfMemoryError | JVM cannot allocate required memory |
| Excessive GC | Frequent garbage collection affects performance |

## 6. String vs StringBuilder

| String | StringBuilder |
|---|---|
| Immutable | Mutable |
| Creates new objects during concatenation | Modifies the existing builder |
| Useful for fixed text | Useful for repeated modifications |

```java
StringBuilder sb = new StringBuilder("Hello");

sb.append(" Java");

System.out.println(sb);
```

## 7. Integer Cache

Java caches commonly used Integer values from -128 to 127 by default.

```java
Integer a = 100;
Integer b = 100;

System.out.println(a == b); // true
```

Use `equals()` for value comparison:

```java
System.out.println(a.equals(b));
```

## 8. Important Assessment Questions

1. Difference between Stack and Heap?
2. What is Garbage Collection?
3. When does an object become eligible for GC?
4. What is a memory leak?
5. Difference between String and StringBuilder?
6. What is StackOverflowError?
7. What is OutOfMemoryError?
8. What is Integer caching?
9. Difference between `==` and `equals()`?

---

# Day 11: AI-Assisted Coding and Code Review

## 1. AI-Assisted Coding

AI coding assistants such as GitHub Copilot help developers:

- Generate boilerplate code.
- Create POJOs.
- Generate collection operations.
- Suggest methods and implementations.
- Explain errors.
- Improve existing code.

## 2. Prompt Engineering

A good prompt should clearly specify:

1. Required class or method.
2. Input and output.
3. Business rules.
4. Validation requirements.
5. Expected coding style.
6. Edge cases.

### Vague Prompt

```text
Create a Student class.
```

### Specific Prompt

```text
Create a Java Student POJO with:
- Private id, name, and subjects fields.
- Constructor and getters.
- Validation for empty names.
- Defensive copying of the subjects list.
- Proper equals(), hashCode(), and toString().
```

A specific prompt generally produces code that is easier to review and test.

## 3. POJO

POJO stands for Plain Old Java Object.

A POJO generally contains:

- Private fields.
- Constructors.
- Getters and setters.
- Business logic when required.
- Object methods such as equals(), hashCode(), and toString() when appropriate.

## 4. Code Review Checklist

When reviewing AI-generated Java code, check:

| Review Area | What to Verify |
|---|---|
| Encapsulation | Fields should generally be private |
| Validation | Validate null and invalid inputs |
| Collections | Choose suitable collection types |
| Defensive Copying | Avoid exposing internal mutable collections |
| equals() | Compare logical object equality |
| hashCode() | Maintain the equals/hashCode contract |
| Exception Handling | Avoid swallowing exceptions |
| Naming | Use meaningful variable and method names |
| Testing | Check normal and edge cases |

## 5. Example: Student POJO

```java
import java.util.*;

class Student {
    private final int id;
    private String name;
    private final List<String> subjects;

    Student(int id, String name, List<String> subjects) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        }

        this.id = id;
        this.name = name;
        this.subjects = new ArrayList<>(subjects);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getSubjects() {
        return Collections.unmodifiableList(subjects);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Student)) return false;

        Student other = (Student) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
}
```

---