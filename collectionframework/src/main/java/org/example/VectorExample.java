package org.example;
import java.util.Vector;

public class VectorExample {
    public static void main(String[] args) {

        Vector<String> tasks = new Vector<>();

        // Adding tasks
        tasks.add("Code Review");
        tasks.add("Unit Testing");
        tasks.add("Deployment");
        tasks.add("Bug Fixing");

        System.out.println("Initial Tasks: " + tasks);

        // Insert an urgent task
        tasks.add(1, "Security Testing");
        System.out.println("After Insertion: " + tasks);

        // Update a task
        tasks.set(2, "Integration Testing");
        System.out.println("After Update: " + tasks);

        // Remove completed task
        tasks.remove("Code Review");
        System.out.println("After Removal: " + tasks);

        // Check whether task exists
        System.out.println("Deployment Pending: "
                + tasks.contains("Deployment"));

        // Display size and capacity
        System.out.println("Total Tasks: " + tasks.size());
        System.out.println("Capacity: " + tasks.capacity());

        // Display all tasks
        for (String task : tasks) {
            System.out.println(task);
        }
    }
}