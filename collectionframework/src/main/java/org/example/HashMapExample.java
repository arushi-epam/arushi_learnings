package org.example;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {

        HashMap<Integer, String> products = new HashMap<>();

        // Adding products
        products.put(101, "Laptop");
        products.put(102, "Keyboard");
        products.put(103, "Mouse");
        products.put(104, "Monitor");

        System.out.println("Products: " + products);

        // Accessing product using key
        System.out.println("Product 102: " + products.get(102));

        // Updating product
        products.put(103, "Wireless Mouse");

        // Checking key and value
        System.out.println("Contains Key 101: "
                + products.containsKey(101));

        System.out.println("Contains Monitor: "
                + products.containsValue("Monitor"));

        // Removing product
        products.remove(104);

        System.out.println("Updated Products: " + products);

        // Iterating through entries
        for (Map.Entry<Integer, String> entry : products.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("Total Products: " + products.size());
    }
}