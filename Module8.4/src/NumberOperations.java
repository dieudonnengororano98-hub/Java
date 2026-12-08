import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class NumberOperations {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 5, 8, 20, 15, 3, 12);

        Predicate<Integer> isOdd = n -> n % 2 != 0;
        Function<Integer, Integer> doubleIt = n -> n * 2;

        int sum = numbers.stream()
                .filter(isOdd)
                .map(doubleIt)
                .reduce(0, (acc, n) -> acc + n);

        System.out.println("Sum: " + sum);
    }
}