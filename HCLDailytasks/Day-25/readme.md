# Day 24 – Spring IoC and Dependency Injection

## Objective
Understand Spring IoC, dependency injection, bean configuration, scopes, and lifecycle management.

## Concepts Covered
- IoC Container and ApplicationContext
- Constructor, Setter, and Field Injection
- @Component, @Service, @Repository
- @Bean and @Configuration
- @Primary and @Qualifier
- Singleton and Prototype scopes
- @PostConstruct and @PreDestroy
- Spring Bean Lifecycle

## Practical: Notification Lab

Implemented a notification system using a `NotificationSender` interface with Email and SMS implementations.

Demonstrated:
- Constructor-based dependency injection.
- Selecting implementations using @Qualifier and @Primary.
- Java configuration using @Bean and @Configuration.
- Singleton and prototype bean instances.
- Bean initialization and destruction lifecycle logs.

## Execution

```bash
mvn spring-boot:run
```

## Expected Outcome
Understand how Spring manages objects, injects dependencies, selects beans, and controls bean scopes and lifecycle.