# M4 – Case Studies: Failure as a First-Class Design Concern

## Advanced Object-Oriented Programming with Java

## Project Overview

This project contains five Java case studies focused on software design, object-oriented programming principles, design patterns, dependency management, and design validation.

Each case study demonstrates how to build maintainable, flexible, and testable software using Java.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Interfaces and Classes
- SOLID Principles
- Design Patterns
- Java Collections
- Java Functional Interfaces
- Java Streams
- Java Reflection
- Custom Annotations

## Project Structure

```text
CO3/
│
├── CaseStudy1/
│   └── Main.java
│
├── CaseStudy2/
│   └── Main.java
│
├── CaseStudy3/
│   └── Main.java
│
├── CaseStudy4/
│   └── Main.java
│
├── CaseStudy5/
│   └── Main.java
│
└── README.md
```

## Case Studies

### Case Study 1: Smart Navigation System

**Concepts Covered:**
- Dependency Inversion Principle (DIP)
- Dependency Injection
- Ports and Adapters
- Loose Coupling
- High Cohesion
- Composition Root
- Law of Demeter
- Blast Radius Analysis

**Implementation:**

Designed a navigation system using interfaces and adapters. The domain logic depends on abstractions instead of directly depending on GPS providers, databases, or notification services.

Fake adapters are also used to demonstrate that the navigation logic can work independently of infrastructure implementations.

### Case Study 2: E-Commerce Platform

**Concepts Covered:**
- SOLID Principles
- Single Responsibility Principle (SRP)
- Open/Closed Principle (OCP)
- Liskov Substitution Principle (LSP)
- Interface Segregation Principle (ISP)
- Factory Method Pattern
- Abstract Factory Pattern
- Builder Pattern
- Dependency Injection
- Composition over Inheritance

**Implementation:**

Created an e-commerce system with different product types, payment methods, discount strategies, and delivery options.

Factory Method creates products, Abstract Factory creates related store components, and Builder constructs orders.

The implementation also demonstrates different payment and delivery combinations.

### Case Study 3: Banking Application

**Concepts Covered:**
- Adapter Pattern
- Decorator Pattern
- Proxy Pattern
- Composite Pattern
- Flyweight Pattern
- Bridge Pattern
- Strategy Pattern
- Observer Pattern
- Command Pattern
- Chain of Responsibility Pattern
- Mediator Pattern
- Transaction State Management

**Implementation:**

Developed a banking application that integrates different payment gateways and demonstrates transaction processing using structural and behavioural design patterns.

It also includes account hierarchies, transaction validation, notifications, audit commands, and dispute handling.

### Case Study 4: Smart Elevator Management System

**Concepts Covered:**
- State Machines
- State Transitions
- Strategy Pattern
- Observer Pattern
- Command Pattern
- Chain of Responsibility Pattern
- Functional Interfaces
- Lambda Expressions
- Predicate
- Function
- Consumer
- Supplier
- Java Streams
- Boolean State Combinations

**Implementation:**

Created an elevator management system that handles floor requests and elevator state transitions.

Different design patterns are used for request handling, notifications, and elevator control. Functional interfaces and Java Streams are used to process requests.

### Case Study 5: Hospital Infrastructure Management

**Concepts Covered:**
- God Class Anti-pattern
- Anemic Domain Model
- Pattern-itis
- Refactoring
- Characterization Testing
- Composite Pattern
- Adapter Pattern
- Decorator Pattern
- Proxy Pattern
- Custom Annotations
- Java Reflection
- Design Validation
- Coupling and Cohesion

**Implementation:**

Designed a hospital infrastructure management system with separate services for patient facilities, maintenance, diagnostics, and emergency notifications.

Composite represents hospital facility hierarchies. Adapter, Decorator, and Proxy demonstrate integration and processing of external medical services.

A custom `@DomainService` annotation and Java Reflection are used to demonstrate design validation.

## How to Run the Project

### Requirements

- Java JDK 21 or later
- Visual Studio Code
- Java Extension Pack for VS Code

### Step 1: Open the Project

Open the `CO3` folder in Visual Studio Code.

### Step 2: Open a Case Study Folder

Open the terminal in VS Code and navigate to the required case study.

For example:

```powershell
cd .\CaseStudy1
```

### Step 3: Compile the Java Program

```powershell
javac Main.java
```

### Step 4: Execute the Program

```powershell
java Main
```

### Running Other Case Studies

Navigate to the required folder before compiling and executing.

For example, from the CO3 root folder:

```powershell
cd .\CaseStudy2
javac Main.java
java Main
```

Repeat the same process for CaseStudy3, CaseStudy4, and CaseStudy5.

## Learning Outcomes

Through these five case studies, the project demonstrates:

1. Understanding and applying SOLID principles.
2. Identifying tight coupling and improving software design.
3. Implementing structural and behavioural design patterns.
4. Using dependency injection and abstraction.
5. Managing application states and events.
6. Applying Java functional programming concepts.
7. Understanding anti-patterns and refactoring techniques.
8. Improving testability, maintainability, and software quality.
9. Using Java Reflection and custom annotations for design validation.

## Conclusion

This project provides practical experience in applying advanced object-oriented programming concepts using Java. The five case studies demonstrate how design principles and patterns can help create flexible, maintainable, reusable, and testable software systems.
