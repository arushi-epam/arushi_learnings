package org.example;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorExample {
    public static void main(String[] args) {

        ArrayList<String> transactions = new ArrayList<>();

        transactions.add("SUCCESS");
        transactions.add("FAILED");
        transactions.add("PENDING");
        transactions.add("FAILED");
        transactions.add("SUCCESS");

        System.out.println("Original Transactions: " + transactions);

        Iterator<String> iterator = transactions.iterator();

        while (iterator.hasNext()) {

            String status = iterator.next();

            if (status.equals("FAILED")) {
                iterator.remove();
            }
        }

        System.out.println("After Removing Failed Transactions: "
                + transactions);
    }
}