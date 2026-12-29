package org.example;

import java.util.TreeMap;
import java.util.Map;

public class TreeMapExample {
    public static void main(String[] args) {

        TreeMap<Integer, Integer> marks = new TreeMap<>();

        // Adding roll numbers and marks
        marks.put(105, 85);
        marks.put(102, 92);
        marks.put(108, 78);
        marks.put(101, 95);
        marks.put(104, 88);

        System.out.println("Sorted Marks: " + marks);

        // First and last entries
        System.out.println("First Entry: " + marks.firstEntry());
        System.out.println("Last Entry: " + marks.lastEntry());

        // Finding nearby keys
        System.out.println("Lower Key than 105: " + marks.lowerKey(105));
        System.out.println("Higher Key than 105: " + marks.higherKey(105));

        // Updating marks
        marks.put(102, 96);

        // Removing entry
        marks.remove(108);

        System.out.println("Updated Marks: " + marks);

        // Descending order
        System.out.println("Descending Order: " + marks.descendingMap());

        // Iterating
        for (Map.Entry<Integer, Integer> entry : marks.entrySet()) {
            System.out.println("Roll No: " + entry.getKey()
                    + ", Marks: " + entry.getValue());
        }
    }
}