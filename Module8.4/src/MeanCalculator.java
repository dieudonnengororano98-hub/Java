import java.util.Arrays;

public class MeanCalculator {

    public static double mean(int[] numbers) {
        return Arrays.stream(numbers)
                .average()
                .orElse(0.0);
    }

    public static void main(String[] args) {
        int[] numbers = {10, 5, 8, 20, 15, 3, 12};
        System.out.println("Mean: " + mean(numbers));
    }
}