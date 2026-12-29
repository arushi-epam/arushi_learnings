package org.example;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> requests = new LinkedHashMap<>();

        // Recording API requests
        requests.put(1001, "GET /users");
        requests.put(1002, "POST /login");
        requests.put(1003, "GET /products");
        requests.put(1004, "DELETE /cart");

        System.out.println("Request History: " + requests);

        // Updating request
        requests.put(1003, "GET /products?page=1");

        // Retrieving request
        System.out.println("Request 1002: " + requests.get(1002));

        // Removing request
        requests.remove(1004);

        System.out.println("Updated History:");

        for (Map.Entry<Integer, String> entry : requests.entrySet()) {
            System.out.println("Request ID: " + entry.getKey()
                    + ", Endpoint: " + entry.getValue());
        }

        System.out.println("Total Requests: " + requests.size());
    }
}