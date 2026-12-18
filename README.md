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

1. Liskov Substitution Principle (LSP)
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

3. Dependency Inversion Principle (DIP)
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


17 December 2026:

Project Presentation Prep

18 December 2026: 

Object Oriented Programming: Four Pillars and Core Concepts
 

Encapsulation
Hid object state with private fields and exposed controlled access through getters and validated setters.
Built a Student class that rejects invalid age and GPA values.

Inheritance
Used extends, super(...) constructor calls, and method overriding with @Override.
Built an Employee hierarchy: Manager, Developer, and a multilevel Intern (Intern -> Developer -> Employee).
Used super.method() to reuse parent logic.

Polymorphism
Compile-time polymorphism: method overloading in a PaymentProcessor class.
Run-time polymorphism: one Payment reference calling different pay() implementations through dynamic dispatch.

Abstraction
Used an abstract class (Vehicle) with an abstract method and a concrete method.
Used an interface (Electric) for a capability that unrelated classes can share.
Learned the difference between abstract classes ("is-a") and interfaces ("can-do").

Constructors, this, and super
Reviewed default, parameterized, and copy-style constructors.
Learned that this() and super() must be the first statement and cannot be used together.
