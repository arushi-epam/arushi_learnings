package org.example;

import java.util.ArrayDeque;

public class ArrayDequeExample {
    public static void main(String[] args) {

        ArrayDeque<String> requests = new ArrayDeque<>();

        // Adding normal requests
        requests.addLast("Report Generation");
        requests.addLast("Data Backup");
        requests.addLast("Log Analysis");

        System.out.println("Initial Queue: " + requests);

        // Adding urgent request at front
        requests.addFirst("Server Down");

        System.out.println("After Urgent Request: " + requests);

        // Checking first and last requests
        System.out.println("First Request: " + requests.peekFirst());
        System.out.println("Last Request: " + requests.peekLast());

        // Processing urgent request
        System.out.println("Processing: " + requests.pollFirst());

        // Removing last request
        System.out.println("Removed Last: " + requests.pollLast());

        System.out.println("Remaining Requests: " + requests);

        // Processing remaining requests
        while (!requests.isEmpty()) {
            System.out.println("Processing: " + requests.pollFirst());
        }

        System.out.println("Queue Empty: " + requests.isEmpty());
    }
}