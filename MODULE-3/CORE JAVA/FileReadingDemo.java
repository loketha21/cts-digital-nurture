
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileReadingDemo {
    public static void main(String[] args) {
        System.out.println("Reading contents of output.txt:\n---");
        
        try (BufferedReader reader = new BufferedReader(new FileReader("output.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("---");
        } catch (IOException e) {
            System.out.println("Error: Could not read file. Check if output.txt exists.");
        }
    }
}