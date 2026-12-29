package org.example;

import java.util.ArrayList;
import java.util.Comparator;

public class ComparatorExample {
    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop", 65000));
        products.add(new Product(102, "Keyboard", 1500));
        products.add(new Product(103, "Monitor", 12000));
        products.add(new Product(104, "Mouse", 800));

        // Sort by product name
        products.sort(
                Comparator.comparing(product -> product.productName)
        );

        System.out.println("Sorted by Name:");

        for (Product product : products) {
            System.out.println(product);
        }

        // Sort by price in descending order
        products.sort(
                Comparator.comparingDouble(
                        (Product product) -> product.price
                ).reversed()
        );

        System.out.println("\nSorted by Price (Descending):");

        for (Product product : products) {
            System.out.println(product);
        }
    }
}