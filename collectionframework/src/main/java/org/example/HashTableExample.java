package org.example;

import java.util.Hashtable;
import java.util.Map;

public class HashTableExample {
    public static void main(String[] args) {

        Hashtable<String, String> config = new Hashtable<>();

        // Adding configurations
        config.put("host", "localhost");
        config.put("port", "8080");
        config.put("database", "mysql");
        config.put("environment", "development");

        System.out.println("Configurations: " + config);

        // Retrieving configuration
        System.out.println("Database: " + config.get("database"));

        // Updating configuration
        config.put("environment", "production");

        // Checking key
        System.out.println("Port Exists: "
                + config.containsKey("port"));

        // Removing configuration
        config.remove("host");

        System.out.println("Updated Configurations:");

        for (Map.Entry<String, String> entry : config.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        System.out.println("Total Configurations: " + config.size());
    }
}