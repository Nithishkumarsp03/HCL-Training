
# Vehicle Management System

## Overview
A Java-based Vehicle Management System
built using Maven.

## Technologies
- Java 21
- Maven
- JUnit 5
- IntelliJ IDEA

## Features
- Add vehicles
- View vehicle details
- Update vehicle information
- Rent vehicles
- Return vehicles
- Delete vehicles
- Calculate rental charges

## Business Rules
- Vehicle IDs must be unique.
- Vehicle name cannot be empty.
- Vehicle price must be positive.
- Only available vehicles can be rented.
- Only rented vehicles can be returned.

## Project Structure
src/main/java - Application source code
src/test/java - Unit test files

## Maven Commands

mvn validate
mvn compile
mvn test
mvn package
mvn install

## Run Application

mvn exec:java -Dexec.mainClass="org.example.Main"

## Testing

JUnit 5 is used to test vehicle
registration, searching, updating,
renting, returning and deletion.

## Debugging

IntelliJ IDEA breakpoints are used
to identify and fix defects.
