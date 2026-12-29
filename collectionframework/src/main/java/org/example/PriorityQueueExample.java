package org.example;
import java.util.PriorityQueue;

public class PriorityQueueExample {
    public static void main(String[] args) {

        PriorityQueue<Integer> tasks = new PriorityQueue<>();

        // Adding task priorities
        tasks.offer(4);
        tasks.offer(1);
        tasks.offer(3);
        tasks.offer(2);
        tasks.offer(5);

        System.out.println("Total Tasks: " + tasks.size());

        // Highest priority task
        System.out.println("Next Priority: " + tasks.peek());

        // Processing tasks
        System.out.println("Processing Tasks:");

        while (!tasks.isEmpty()) {
            System.out.println("Processing Priority: " + tasks.poll());
        }

        // Checking queue status
        System.out.println("Queue Empty: " + tasks.isEmpty());
    }
}