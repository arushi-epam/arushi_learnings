package org.solidprinciples;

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

        CloudStorage storage = new AWSStorage();

        storage.uploadFile("employee_records.pdf");
        storage.downloadFile("employee_records.pdf");

        // Replacing AWSStorage with AzureStorage
        // without changing the operations performed

        storage = new AzureStorage();

        storage.uploadFile("employee_records.pdf");
        storage.downloadFile("employee_records.pdf");


        // 4. Interface Segregation Principle (ISP)

        System.out.println("\n=== Interface Segregation Principle ===");

        Developer developer = new Developer();
        developer.read();
        developer.write();

        Auditor auditor = new Auditor();
        auditor.read();

        Administrator admin = new Administrator();
        admin.read();
        admin.write();
        admin.delete();


        // 5. Dependency Inversion Principle (DIP)

        System.out.println("\n=== Dependency Inversion Principle ===");

        Database mysql = new MySQLDatabase();
        mysql.save();

        Database mongodb = new MongoDBDatabase();
        mongodb.save();

    }
}