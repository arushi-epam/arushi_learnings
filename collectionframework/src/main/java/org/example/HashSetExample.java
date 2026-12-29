package org.example;

import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {

        HashSet<String> emails = new HashSet<>();

        // Adding email addresses
        emails.add("user1@gmail.com");
        emails.add("admin@epam.com");
        emails.add("user2@gmail.com");
        emails.add("user1@gmail.com");
        emails.add("support@epam.com");

        System.out.println("Unique Emails: " + emails);

        // Checking whether an email exists
        System.out.println("Email Exists: " +
                emails.contains("admin@epam.com"));

        // Removing an email
        emails.remove("user2@gmail.com");

        System.out.println("After Removal: " + emails);

        // Total unique emails
        System.out.println("Total Emails: " + emails.size());

        // Iterating through HashSet
        for (String email : emails) {
            System.out.println(email);
        }
    }
}

