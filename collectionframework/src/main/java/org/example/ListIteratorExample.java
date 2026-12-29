package org.example;
import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorExample {
    public static void main(String[] args) {

        ArrayList<String> versions = new ArrayList<>();

        versions.add("v1.0");
        versions.add("v1.1");
        versions.add("v2.0");
        versions.add("v2.1");

        ListIterator<String> iterator = versions.listIterator();

        // Forward traversal
        System.out.println("Forward Traversal:");

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Backward traversal
        System.out.println("Backward Traversal:");

        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
    }
}