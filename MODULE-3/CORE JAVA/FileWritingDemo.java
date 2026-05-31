
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileWritingDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a line of text to write to file: ");
        String textInput = scanner.nextLine();

        try (FileWriter writer = new FileWriter("output.txt")) {
            writer.write(textInput);
            System.out.println("Success! Data successfully written to output.txt.");
        } catch (IOException e) {
            System.out.println("An error occurred during file operations: " + e.getMessage());
        }
    }
}