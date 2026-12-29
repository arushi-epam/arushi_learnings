package org.example;

import java.util.ArrayList;
import java.util.Collections;

class Product implements Comparable<Product> {

    int productId;
    String productName;
    double price;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    @Override
    public int compareTo(Product other) {
        return Double.compare(this.price, other.price);
    }

    @Override
    public String toString() {
        return productId + " - " + productName + " - " + price;
    }
}

public class ComparableExample {
    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop", 65000));
        products.add(new Product(102, "Keyboard", 1500));
        products.add(new Product(103, "Monitor", 12000));
        products.add(new Product(104, "Mouse", 800));

        System.out.println("Before Sorting:");

        for (Product product : products) {
            System.out.println(product);
        }

        Collections.sort(products);

        System.out.println("\nAfter Sorting by Price:");

        for (Product product : products) {
            System.out.println(product);
        }
    }
}