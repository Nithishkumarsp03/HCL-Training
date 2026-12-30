# Assignment 10 — SOLID and Design Patterns

## Objective
Demonstrate Single Responsibility Principle, Strategy, constructor injection, Factory, Adapter, Repository, and Builder patterns using Java and Spring Boot.

## Implementation
- Separated order validation, persistence, and email notification.
- Implemented Card and UPI payment strategies.
- Used constructor injection with `PaymentStrategy` abstraction.
- Added Factory, Adapter, Repository, and Builder examples.
- Included a class diagram and design rationale.

## Run
1. Open the project in IntelliJ IDEA.
2. Configure Java 17 and Spring Boot dependencies.
3. Run the Spring Boot application after adding the main application class.
4. Integrate a controller or test to invoke `OrderService.placeOrder()`.

## Design Note
Patterns should be introduced only when they solve a real design problem. Unnecessary abstractions increase complexity and maintenance effort.