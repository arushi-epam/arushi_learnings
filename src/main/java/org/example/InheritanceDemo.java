package org.example;
// Base class (superclass)
class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double getMonthlySalary() {
            return baseSalary;
    }

    public void printDetails() {
        System.out.println("Name: " + name + " | Role: " + getRole()
                    + " | Salary: " + getMonthlySalary());
    }

    public String getRole() {
        return "Employee";
    }
}

// Child of Employee
class Manager extends Employee {
    private int teamSize;

    public Manager(String name, double baseSalary, int teamSize) {
        super(name, baseSalary);
        this.teamSize = teamSize;
    }

    @Override
    public double getMonthlySalary() {
        return baseSalary + teamSize * 500;   // bonus per team member
    }

    @Override
    public String getRole() {
        return "Manager";
    }
}

class Developer extends Employee {
    private String language;

    public Developer(String name, double baseSalary, String language) {
        super(name, baseSalary);
        this.language = language;
    }

    @Override
    public String getRole() {
        return "Developer (" + language + ")";
    }
}

    // Multilevel inheritance: Intern -> Developer -> Employee

class Intern extends Developer {
    public Intern(String name, double baseSalary, String language) {
        super(name, baseSalary, language);
    }

    @Override
    public double getMonthlySalary() {
        return super.getMonthlySalary() * 0.5;   // reuses parent's logic, then reduces it
    }

    @Override
    public String getRole() {
        return "Intern - " + super.getRole();
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ravi", 3000),
                new Manager("Priya", 5000, 4),
                new Developer("Arjun", 4000, "Java"),
                new Intern("Meera", 2000, "Python")
        };

        // Polymorphism: each object uses its own overridden methods
        for (Employee e : staff) {
            e.printDetails();
        }
    }
}