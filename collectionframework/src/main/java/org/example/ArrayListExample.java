import java.util.ArrayList;
public class ArrayListExample {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        // Adding elements
        names.add("Arushi");
        names.add("Himanshu");
        names.add("Shweta");
        names.add("Aditya");

        System.out.println("ArrayList: " + names);

        // Checking size
        System.out.println("Size: " + names.size());

        // Accessing an element
        System.out.println("First element: " + names.get(0));

        // Removing an element
        names.remove("Shweta");

        // Checking size
        System.out.println("Size: " + names.size());

        // Checking if an element exists
        System.out.println("Contains Arushi: " + names.contains("Arushi"));

        // Updating an element
        names.set(2, "Amit");

        // Iterating
        for (String name : names) {
            System.out.println(name);
        }
    }
}