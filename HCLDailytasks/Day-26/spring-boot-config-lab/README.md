# Day 25 – Spring Boot Configuration Lab

## Concepts Covered
- Spring Initializr and Spring Boot starters
- Auto-configuration and conditional beans
- Layered project structure
- application.yml and external configuration
- @ConfigurationProperties
- Development and production profiles
- Spring Boot Actuator
- Spring Boot DevTools

## Practical Implementation

Created a Spring Boot application using Web and Actuator starters.

Externalised three application settings:
- Application name
- Environment
- Maximum users

Implemented separate development and production profiles with different ports and configuration values.

## Run

Development:

```bash
mvn spring-boot:run
```

Production:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

## Test Endpoints

- http://localhost:8081/config
- http://localhost:8081/health-check
- http://localhost:8081/actuator/health
- http://localhost:8081/actuator/conditions

## Auto-Configuration Report

```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--debug
```

Review the positive and negative matches in the startup logs.