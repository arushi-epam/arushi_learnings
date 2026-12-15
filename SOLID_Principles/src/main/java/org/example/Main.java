package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Single Responsibility Principle (SRP)
        SalaryCalculator salary = new SalaryCalculator();
        salary.calculateSalary();

        EmployeeRepository employee = new EmployeeRepository();
        employee.saveEmployee();

        EmailService email = new EmailService();
        email.sendEmail();

        // Open/Closed Principle (OCP)
        Payment card = new CardPayment();
        card.pay();

        Payment upi = new UPIPayment();
        upi.pay();
    }
}
