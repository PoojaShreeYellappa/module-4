import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        // Create an ArrayList of Strings
        ArrayList<String> names = new ArrayList<>();

        // Add 5 names
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("David");
        names.add("Eve");

        System.out.println("Original list: " + names);

        // Remove 1 name (for example, "Charlie")
        names.remove("Charlie"); // can also use index: names.remove(2);

        // Print the final list
        System.out.println("Final list after removal: " + names);
    }
}
