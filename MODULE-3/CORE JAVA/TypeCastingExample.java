
public class TypeCastingExample {
    public static void main(String[] args) {
        // Double to int (Narrowing Casting)
        double originalDouble = 9.78;
        int castedInt = (int) originalDouble;
        System.out.println("Original double: " + originalDouble);
        System.out.println("Casted int (fractional part lost): " + castedInt);

        // Int to double (Widening Casting)
        int originalInt = 25;
        double castedDouble = originalInt;
        System.out.println("\nOriginal int: " + originalInt);
        System.out.println("Casted double: " + castedDouble);
    }
}