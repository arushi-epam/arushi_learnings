package org.example;
// PolymorphismDemo.java

// Common contract (abstraction)
interface Payment {
    void pay(double amount);
    String getMethodName();
}

class CreditCardPayment implements Payment {
    private String last4Digits;

    public CreditCardPayment(String last4Digits) {
        this.last4Digits = last4Digits;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " by " + getMethodName()
                + " ending " + last4Digits);
    }

    @Override
    public String getMethodName() {
        return "Credit Card";
    }
}

class UpiPayment implements Payment {
    private String upiId;

    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via UPI (" + upiId + ")");
    }

    @Override
    public String getMethodName() {
        return "UPI";
    }
}

class CashPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " in cash");
    }

    @Override
    public String getMethodName() {
        return "Cash";
    }
}

// Compile-time polymorphism: method overloading
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class PolymorphismDemo {
    public static void main(String[] args) {
        // Run-time polymorphism: one reference type, many behaviors
        Payment[] payments = {
                new CreditCardPayment("4242"),
                new UpiPayment("ravi@bank"),
                new CashPayment()
        };

        for (Payment p : payments) {
            p.pay(250.0);   // Java picks the correct pay() for each object at run time
        }

        // Compile-time polymorphism: the compiler picks the overload based on arguments
        Calculator calc = new Calculator();
        System.out.println("add(2, 3) = " + calc.add(2, 3));           // int version
        System.out.println("add(2.5, 3.0) = " + calc.add(2.5, 3.0));   // double version
        System.out.println("add(1, 2, 3) = " + calc.add(1, 2, 3));     // three-argument version
    }
}