
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LambdaSortDemo {
    public static void main(String[] args) {
        List<String> frameworkList = new ArrayList<>();
        frameworkList.add("Spring Boot");
        frameworkList.add("Angular");
        frameworkList.add("React");
        frameworkList.add("Express");

        System.out.println("Unsorted List: " + frameworkList);

        // Sort via Lambda statement comparing lexical strings
        Collections.sort(frameworkList, (s1, s2) -> s1.compareTo(s2));

        System.out.println("Sorted List (Alphabetical): " + frameworkList);
    }
}