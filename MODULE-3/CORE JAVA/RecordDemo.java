
import java.util.List;

record Person(String name, int age) {}

public class RecordDemo {
    public static void main(String[] args) {
        Person p1 = new Person("Anj", 21);
        Person p2 = new Person("Anu", 17);
        Person p3 = new Person("Div", 23);

        List<Person> people = List.of(p1, p2, p3);
        System.out.println("All registered structural records: " + people);

        System.out.println("\nAdults filtering (Age >= 18):");
        people.stream()
              .filter(person -> person.age() >= 18)
              .forEach(System.out::println);
    }
}