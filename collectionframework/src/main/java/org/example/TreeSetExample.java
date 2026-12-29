package org.example;

import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {

        TreeSet<Integer> prices = new TreeSet<>();

        // Adding product prices
        prices.add(1500);
        prices.add(800);
        prices.add(2500);
        prices.add(1200);
        prices.add(800);
        prices.add(3000);

        System.out.println("Sorted Prices: " + prices);

        // Lowest and highest prices
        System.out.println("Lowest Price: " + prices.first());
        System.out.println("Highest Price: " + prices.last());

        // Finding prices relative to a value
        System.out.println("Price Lower Than 1500: "
                + prices.lower(1500));

        System.out.println("Price Higher Than 1500: "
                + prices.higher(1500));

        // Finding floor and ceiling
        System.out.println("Floor of 1300: "
                + prices.floor(1300));

        System.out.println("Ceiling of 1300: "
                + prices.ceiling(1300));

        // Removing a price
        prices.remove(2500);

        System.out.println("After Removal: " + prices);

        // Descending order
        System.out.println("Descending Prices: "
                + prices.descendingSet());
    }
}