import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>(Arrays.asList(
                new Person("Anna", 30, "New York"),
                new Person("Mikko", 22, "Helsinki"),
                new Person("John", 45, "New York"),
                new Person("Sofia", 28, "London"),
                new Person("Liam", 19, "New York"),
                new Person("Emma", 35, "Helsinki")
        ));

        System.out.println("Original list:");
        people.forEach(p -> System.out.println(p));

        Comparator<Person> byAge = (p1, p2) -> Integer.compare(p1.getAge(), p2.getAge());
        people.sort(byAge);

        System.out.println("\nSorted by age (ascending):");
        people.forEach(p -> System.out.println(p));

        people.removeIf(p -> !p.getCity().equals("New York"));

        System.out.println("\nOnly people from New York:");
        people.forEach(p -> System.out.println(p));
    }
}