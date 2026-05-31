
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        String choice;

        do {
            System.out.print("Enter student name to add: ");
            String name = scanner.nextLine();
            students.add(name);

            System.out.print("Do you want to add another name? (yes/no): ");
            choice = scanner.nextLine();
        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("\n--- Student Roster ---");
        for (String student : students) {
            System.out.println(student);
        }
    }
}