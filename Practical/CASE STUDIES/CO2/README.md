# AOOP – CO2 Case Studies

## Advanced Object-Oriented Programming with Java

This repository contains five Java-based case studies covering important Object-Oriented Programming concepts, Design by Contract, SOLID principles, design patterns, contract testing, and software design.

## Technologies Used

- Java 21
- Visual Studio Code
- Java Compiler (javac)
- Object-Oriented Programming
- Git and GitHub

---

# Case Study 1 – Smart Parking Management System

### Topic: Design by Contract

**Description:**

This case study demonstrates Design by Contract in a Smart Parking Management System. It uses preconditions, postconditions, and invariants to ensure that parking allocation follows defined rules.

### Classes and Files

- `SpotAllocator.java` – Defines the parking allocation interface.
- `StandardSpotAllocator.java` – Implements standard parking allocation.
- `PrioritySpotAllocator.java` – Implements priority-based allocation.
- `CompactSpotAllocator.java` – Handles compact vehicle parking.
- `SaboteurSpotAllocator.java` – Demonstrates an incorrect implementation.
- `ParkingContractTest.java` – Tests the parking allocation contract.
- `Main.java` – Executes the parking system.

### Concepts Used

- Design by Contract
- Preconditions
- Postconditions
- Class Invariants
- Interfaces
- Contract Testing
- Implementation Testing

### Execution

```bash
cd CaseStudy1
javac *.java
java Main
java ParkingContractTest
```

---

# Case Study 2 – Online Banking System

### Topic: Liskov Substitution Principle (LSP)

**Description:**

This case study demonstrates the Liskov Substitution Principle using different types of bank accounts. It shows how subclasses should follow the behaviour and contract of their parent class.

### Classes and Interfaces

- `BankAccount` – Abstract parent class.
- `Withdrawable` – Interface for accounts supporting withdrawals.
- `SavingsAccount` – Implements savings account operations.
- `CurrentAccount` – Supports withdrawals with an overdraft limit.
- `FixedDepositAccount` – Supports deposits without ordinary withdrawals.
- `Main.java` – Executes the banking system.

### Concepts Used

- Liskov Substitution Principle
- Inheritance
- Abstract Classes
- Interfaces
- Preconditions and Postconditions
- Substitutability
- Contract Preservation

### Execution

```bash
cd CaseStudy2
javac Main.java
java Main
```

---

# Case Study 3 – University Course Registration System

### Topic: Interfaces, Abstract Classes and Sealed Classes

**Description:**

This case study demonstrates a university course registration system. Different types of courses support registration, assessment and prerequisite checking through separate interfaces.

### Classes and Interfaces

- `Registerable` – Defines course registration.
- `Assessable` – Defines grade calculation.
- `PrerequisiteCheckable` – Defines prerequisite checking.
- `Course` – Sealed abstract parent class.
- `RegularCourse` – Represents regular courses.
- `LabCourse` – Represents laboratory courses.
- `ElectiveCourse` – Represents elective courses.
- `Main.java` – Executes the course registration system.

### Concepts Used

- Interfaces
- Abstract Classes
- Sealed Classes
- Inheritance
- Interface Segregation Principle
- Extensibility
- Cost of Change

### Execution

```bash
cd CaseStudy3
javac Main.java
java Main
```

---

# Case Study 4 – E-Commerce Payment System

### Topic: Contract Testing and Debugging

**Description:**

This case study demonstrates an e-commerce payment system with three payment methods: Credit Card, UPI and Net Banking. A common payment contract is used to test whether all payment implementations follow the same rules.

### Classes and Interfaces

- `PaymentProcessor` – Defines the payment interface.
- `BasePaymentProcessor` – Provides common payment validation.
- `CreditCardProcessor` – Implements credit card payment.
- `UpiProcessor` – Implements UPI payment.
- `NetBankingProcessor` – Implements net banking payment.
- `PaymentContractTest` – Tests payment implementations.
- `Main.java` – Executes the payment system.

### Concepts Used

- Interfaces
- Contract Testing
- Preconditions
- Postconditions
- Exception Handling
- Debugging
- Code Reusability

### Execution

```bash
cd CaseStudy4
javac Main.java
java Main
```

---

# Case Study 5 – Hospital Management System

### Topic: Cost of Change and SOLID Principles

**Description:**

This case study demonstrates a hospital management system using SOLID principles and design patterns. It includes patient registration, appointment scheduling, notifications and billing.

### Classes and Interfaces

- `PaymentStrategy` – Defines the payment strategy interface.
- `CardPayment` – Implements card payment.
- `UpiPayment` – Implements UPI payment.
- `PaymentFactory` – Creates payment objects.
- `Observer` – Defines the notification interface.
- `PatientNotification` – Sends patient notifications.
- `AppointmentService` – Manages appointments.
- `PatientRegistration` – Handles patient registration.
- `BillingService` – Handles hospital billing.
- `Main.java` – Executes the hospital management system.

### Concepts Used

**SOLID Principles:**

1. SRP – Single Responsibility Principle
2. OCP – Open/Closed Principle
3. LSP – Liskov Substitution Principle
4. ISP – Interface Segregation Principle
5. DIP – Dependency Inversion Principle

**Design Patterns:**

- Strategy Pattern
- Factory Pattern
- Observer Pattern

### Execution

```bash
cd CaseStudy5
javac Main.java
java Main
```

---

# Project Folder Structure

```text
CO 2/
│
├── CaseStudy1/
│   ├── Main.java
│   ├── SpotAllocator.java
│   ├── StandardSpotAllocator.java
│   ├── PrioritySpotAllocator.java
│   ├── CompactSpotAllocator.java
│   ├── SaboteurSpotAllocator.java
│   └── ParkingContractTest.java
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

---

# How to Run the Project

### Requirements

- Install Java JDK 21.
- Install Visual Studio Code.
- Open the project folder in VS Code.
- Open the integrated terminal.

### Compile and Run

Navigate to the required case study folder and execute:

```bash
javac Main.java
java Main
```

For Case Study 1, compile all Java files:

```bash
javac *.java
java Main
```

---

# Learning Outcomes

After completing these five case studies, the following concepts were practised:

- Understanding Design by Contract.
- Applying preconditions, postconditions and invariants.
- Understanding the Liskov Substitution Principle.
- Using interfaces and abstract classes.
- Implementing sealed classes in Java.
- Performing contract testing.
- Identifying and debugging implementation errors.
- Applying all five SOLID principles.
- Implementing Strategy, Factory and Observer design patterns.
- Understanding software maintainability and cost of change.

---

## Conclusion

These five case studies demonstrate how object-oriented programming principles and software design techniques can be applied to real-world systems such as parking management, banking, university registration, e-commerce and hospital management.

The project helped develop practical understanding of Java programming, reusable code, testing, debugging and maintainable software design.

**Language:** Java 21  
**IDE:** Visual Studio Code  
**Subject:** Advanced Object-Oriented Programming (AOOP)
