<img width="1459" height="2268" alt="image" src="https://github.com/user-attachments/assets/be9ef124-1698-4706-b710-ae3fd6e8cba6" />Arushi Learnings

This repository documents my daily learning progress, hands-on practice, and technical concepts explored during my training.



Daily Learning Log



14 December 2026 : 



Object oriented Programming 
Four pillars of OOP




Previous Learnings :

Git

Git Branching

Git Merge and Rebase

Git Cherry-pick

Git Stash

Forking

Pull Requests

Maven

Maven Project Structure

pom.xml

Dependencies

Plugins

Maven Profiles

Local .m2 Repository

Java

OOP Concepts




15 December 2026 :

Topics Learned
 1. SOLID Principles in Java
Learned the five SOLID principles used in Object-Oriented Design:

- Single Responsibility Principle (SRP):
  A class should have one main responsibility and one reason to change.

- Open/Closed Principle (OCP):
  Classes should be open for extension but closed for modification.

- Liskov Substitution Principle (LSP):
  Subclasses should be substitutable for their parent classes
  without breaking expected behavior.

- Interface Segregation Principle (ISP):
  Classes should not be forced to implement methods they do not need.

- Dependency Inversion Principle (DIP):
  High-level modules should depend on abstractions rather than
  concrete implementations.

2. Hands-on Java Practice
- Created a Maven project named `SOLID_Principles`.
- Implemented the Single Responsibility Principle using:
  - SalaryCalculator
  - EmployeeRepository
  - EmailService
- Implemented the Open/Closed Principle using:
  - Payment interface
  - CardPayment
  - UPIPayment
  - PayPalPayment
- Practiced interfaces, method overriding, and runtime polymorphism.
- Understood why abstract interface methods cannot have a body.


16 December 2026: 


Hands-on Java Practice
Completed practical implementations of all five SOLID principles.

Liskov Substitution Principle (LSP)
Understood how subclasses should be substitutable for their parent classes.
Implemented LSP using:
Bird
Sparrow
Penguin
FlyingBird interface
Practiced inheritance and method overriding.

2. Interface Segregation Principle (ISP)
Learned why interfaces should be small and focused.
Understood that classes should not implement unnecessary methods.
Implemented ISP using:
Workable interface
Eatable interface
Human class
Robot class

4. Dependency Inversion Principle (DIP)
Learned how high-level modules depend on abstractions rather than concrete implementations.
Implemented DIP using:
Database interface
MySQLDatabase
PostgreSQLDatabase

Practiced interface-based programming and loose coupling
Created a single Main.java to execute all implementations.
Practiced interfaces, inheritance, polymorphism, and method overriding.
Organized multiple classes and interfaces within individual Java files.
Successfully executed the Java program in IntelliJ IDEA.
