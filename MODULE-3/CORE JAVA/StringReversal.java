
import java.util.Scanner;

public class StringReversal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to reverse: ");
        String original = scanner.nextLine();

        StringBuilder stringBuilder = new StringBuilder(original);
        String reversed = stringBuilder.reverse().toString();

        System.out.println("Reversed String: " + reversed);
    }
}