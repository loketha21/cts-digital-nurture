
public class PatternMatchingSwitch {

    public static void checkObjectType(Object obj) {
        // Pattern matching via switch expression syntax (Java 21)
        switch (obj) {
            case Integer i -> System.out.println("Type: Integer, Value squared: " + (i * i));
            case String s  -> System.out.println("Type: String, Characters length: " + s.length());
            case Double d  -> System.out.println("Type: Double, Absolute value: " + Math.abs(d));
            case null      -> System.out.println("Object argument reference points to a Null resource.");
            default        -> System.out.println("Type unhandled: Unknown object metadata structure.");
        }
    }

    public static void main(String[] args) {
        checkObjectType(25);
        checkObjectType("Microservices Setup");
        checkObjectType(-45.67);
        checkObjectType(null);
    }
}