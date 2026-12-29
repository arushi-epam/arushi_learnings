package org.example;
import java.util.LinkedHashSet;

public class LinkedHashSetExample {
    public static void main(String[] args) {

        LinkedHashSet<String> visitedPages = new LinkedHashSet<>();

        // Recording page visits
        visitedPages.add("/home");
        visitedPages.add("/products");
        visitedPages.add("/cart");
        visitedPages.add("/products");
        visitedPages.add("/checkout");
        visitedPages.add("/home");

        System.out.println("Visited Pages: " + visitedPages);

        // Checking whether a page was visited
        System.out.println("Cart Visited: " +
                visitedPages.contains("/cart"));

        // Removing a page
        visitedPages.remove("/cart");

        System.out.println("After Removal: " + visitedPages);

        // Counting unique pages
        System.out.println("Unique Pages: " + visitedPages.size());

        // Iterating in insertion order
        for (String page : visitedPages) {
            System.out.println(page);
        }
    }
}