package org.example;

class Student {
    private String name;
    private int age;
    private double gpa;

    // Constructor with validation
    public Student(String name, int age, double gpa) {
        setName(name);
        setAge(age);
        setGpa(gpa);
    }

    // Getters: read-only access
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGpa() {
        return gpa;
    }

    // Setters with validation: controlled modification
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException("Age must be between 5 and 100");
        }
        this.age = age;
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + ", gpa=" + gpa + "}";
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        Student s = new Student("Arushi", 21, 3.8);
        System.out.println(s);

        // Valid update
        s.setGpa(3.9);
        System.out.println("Updated GPA: " + s.getGpa());

        // Invalid update is rejected by the validation logic
        try {
            s.setGpa(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // s.age = 10;  // Compile error: 'age' has private access
    }
}
