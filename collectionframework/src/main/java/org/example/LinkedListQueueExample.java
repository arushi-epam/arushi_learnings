package org.example;

import java.util.LinkedList;
import java.util.Queue;

public class LinkedListQueueExample {
    public static void main(String[] args) {

        Queue<String> requests = new LinkedList<>();

        // Adding support requests
        requests.offer("Password Reset");
        requests.offer("Account Unlock");
        requests.offer("Access Permission");
        requests.offer("Software Installation");

        System.out.println("Pending Requests: " + requests);

        // Checking next request
        System.out.println("Next Request: " + requests.peek());

        // Processing first request
        System.out.println("Processing: " + requests.poll());

        System.out.println("Remaining Requests: " + requests);

        // Adding another request
        requests.offer("VPN Access");

        System.out.println("Updated Queue: " + requests);

        // Processing all remaining requests
        while (!requests.isEmpty()) {
            System.out.println("Resolved: " + requests.poll());
        }

        System.out.println("All Requests Processed: " + requests.isEmpty());
    }
}