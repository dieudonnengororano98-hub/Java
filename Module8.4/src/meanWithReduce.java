public static double meanWithReduce(int[] numbers) {
    if (numbers.length == 0) {
        return 0.0;
    }
    int sum = Arrays.stream(numbers).reduce(0, (acc, n) -> acc + n);
    return (double) sum / numbers.length;
}

void main() {
}