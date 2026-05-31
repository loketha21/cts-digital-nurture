
import java.util.HashMap;
import java.util.Scanner;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> studentMap = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        // Prepopulate or take manual input variations
        studentMap.put(101, "Alice");
        studentMap.put(102, "Bob");
        studentMap.put(103, "Charlie");

        System.out.println("Database active with records for IDs: 101, 102, 103");
        System.out.print("Enter Student ID to lookup: ");
        int lookupId = scanner.nextInt();

        if (studentMap.containsKey(lookupId)) {
            System.out.println("Match Found: Name associated with ID " + lookupId + " is " + studentMap.get(lookupId));
        } else {
            System.out.println("Error: Student ID not found in mapping records.");
        }
    }
}