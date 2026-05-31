
public class OperatorPrecedence {
    public static void main(String[] args) {
        int result = 10 + 5 * 2;
        System.out.println("Expression: 10 + 5 * 2");
        System.out.println("Result: " + result);
        
        System.out.println("\nExplanation of Order of Operations:");
        System.out.println("1. Multiplication (*) has a higher precedence than addition (+).");
        System.out.println("2. Therefore, '5 * 2' is evaluated first, which equals 10.");
        System.out.println("3. Then, '10 + 10' is evaluated, resulting in a total of 20.");
    }
}