# Day 13 – Lambda Expressions and Functional Programming

## Topics Covered

- Lambda expressions and syntax
- Functional interfaces
- Predicate, Function, Consumer, Supplier
- Effectively final variable capture
- Predicate composition: `and()`, `or()`, `negate()`
- Function composition: `andThen()`, `compose()`
- Four types of method references
- Custom `@FunctionalInterface`

## Practical Task: Product Filter Engine

Developed a Java-based product filtering system using functional programming.

### Features

1. Created a Product class with ID, name, category, price, and stock status.
2. Filtered products using composed Predicates.
3. Used `and()`, `or()`, and `negate()` for filtering.
4. Transformed product names using Function composition.
5. Printed product details using Consumer.
6. Created a default product using Supplier.
7. Implemented a custom Discount functional interface.
8. Practised method references.

## Key Learning Outcomes

- Reduced boilerplate code using lambda expressions.
- Understood built-in functional interfaces.
- Learned functional interface composition.
- Practised method references.
- Applied functional programming to a real-world product filtering problem.

## Run the Project

```bash
javac Product.java ProductFilterEngine.java
java ProductFilterEngine
```

## Git Commit

```bash
git add .
git commit -m "day-13: lambda-expressions-functional-programming"
git push
```