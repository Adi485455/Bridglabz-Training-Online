import java.util.Arrays;
import java.util.Scanner;

public class NumberFactors {
    private static final int INITIAL_FACTOR_CAPACITY = 10;
    private static final int MINIMUM_POSITIVE_NUMBER = 1;
    private static final int ZERO = 0;
    private static final int ONE = 1;
    private static final int TWO = 2;

    public static void main(String[] args) {
        // Create the input reader and request a positive integer.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a positive integer: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Enter an integer.");
                return;
            }
            int number = input.nextInt();

            // Reject zero and negative values because this program lists positive factors.
            if (number < MINIMUM_POSITIVE_NUMBER) {
                System.err.println("Invalid number. Enter a positive integer.");
                return;
            }

            // Find each factor, growing the array when it has no free capacity.
            int[] factors = new int[INITIAL_FACTOR_CAPACITY];
            int factorCount = ZERO;
            for (int candidate = ONE; candidate <= number; candidate++) {
                if (number % candidate == ZERO) {
                    if (factorCount == factors.length) {
                        int newCapacity = factors.length * TWO;
                        if (newCapacity < factors.length) {
                            System.err.println("Too many factors to store.");
                            return;
                        }
                        factors = Arrays.copyOf(factors, newCapacity);
                    }
                    factors[factorCount] = candidate;
                    factorCount++;
                }
                if (candidate == number) {
                    break;
                }
            }

            // Display only the populated portion of the factors array.
            int[] storedFactors = Arrays.copyOf(factors, factorCount);
            System.out.println("Factors of " + number + ": " + Arrays.toString(storedFactors));
        }
    }
}
