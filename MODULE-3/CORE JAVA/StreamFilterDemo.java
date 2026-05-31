
import java.util.List;
import java.util.stream.Collectors;

public class StreamFilterDemo {
    public static void main(String[] args) {
        List<Integer> numericValues = List.of(12, 35, 44, 57, 90, 101, 204);
        System.out.println("Master List: " + numericValues);

        List<Integer> cleanEvens = numericValues.stream()
                                                .filter(n -> n % 2 == 0)
                                                .collect(Collectors.toList());

        System.out.println("Filtered Evens List: " + cleanEvens);
    }
}