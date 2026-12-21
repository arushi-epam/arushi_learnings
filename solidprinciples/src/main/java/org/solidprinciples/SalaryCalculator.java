package org.solidprinciples;
/* Practising first principle of SOLID:
   Single Responsibility Principle

    Here each class has a different responsibility */

public class SalaryCalculator {
    void calculateSalary() {
        System.out.println("Calculating Salary");
    }
}
class EmployeeRepository {
    void saveEmployee() {
        System.out.println("Saving Employee details");
    }
}
class EmailService {
    void sendEmail() {
        System.out.println("Sending email");
    }
}
