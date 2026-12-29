package org.example;
import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {

        LinkedList<String> names = new LinkedList<>();

        // Adding elements
        names.add("Arushi");
        names.add("Himanshu");
        names.add("Shweta");

        // Adding at beginning
        names.addFirst("Amit");

        // Adding at end
        names.addLast("Sneha");

        System.out.println("LinkedList: " + names);

        // Accessing elements
        System.out.println("First: " + names.getFirst());
        System.out.println("Last: " + names.getLast());

        // Removing elements
        names.removeFirst();
        names.removeLast();

        System.out.println("After removal: " + names);

        // Iterating
        for (String name : names) {
            System.out.println(name);
        }
    }
}