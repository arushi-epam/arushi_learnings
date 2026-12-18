package org.example;

public class Main {
    public static void main(String[] args) {

        // 1. Single Responsibility Principle (SRP)

        System.out.println("=== Single Responsibility Principle ===");

        SalaryCalculator salary = new SalaryCalculator();
        salary.calculateSalary();

        EmployeeRepository employee = new EmployeeRepository();
        employee.saveEmployee();

        EmailService email = new EmailService();
        email.sendEmail();


        // 2. Open/Closed Principle (OCP)

        System.out.println("\n=== Open/Closed Principle ===");

        Payment card = new CardPayment();
        card.pay();

        Payment upi = new UPIPayment();
        upi.pay();

        Payment paypal = new PayPalPayment();
        paypal.pay();


        // 3. Liskov Substitution Principle (LSP)

        System.out.println("\n=== Liskov Substitution Principle ===");

        Bird sparrow = new Sparrow();
        sparrow.eat();

        Bird penguin = new Penguin();
        penguin.eat();

        FlyingBird flyingBird = new Sparrow();
        flyingBird.fly();

        Penguin penguin1 = new Penguin();
        penguin1.swim();


        // 4. Interface Segregation Principle (ISP)

        System.out.println("\n=== Interface Segregation Principle ===");

        Human human = new Human();
        human.work();
        human.eat();

        Robot robot = new Robot();
        robot.work();


        // 5. Dependency Inversion Principle (DIP)

        System.out.println("\n=== Dependency Inversion Principle ===");

        Database mysql = new MySQLDatabase();
        mysql.save();

        Database postgres = new PostgreSQLDatabase();
        postgres.save();

    }
}