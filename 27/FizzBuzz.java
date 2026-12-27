import java.util.Scanner;

public class FizzBuzz {
    private static final int MINIMUM_POSITIVE_NUMBER = 1;
    private static final int ZERO = 0;
    private static final int FIZZ_DIVISOR = 3;
    private static final int BUZZ_DIVISOR = 5;

    public static void main(String[] args) {
        // Create the input reader and request a positive integer.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a positive integer: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Enter an integer.");
                return;
            }
            int number = input.nextInt();

            // Reject values outside the positive-integer range.
            if (number < MINIMUM_POSITIVE_NUMBER) {
                System.err.println("Invalid number. Enter a positive integer.");
                return;
            }

            // Create a result entry for every value from one through the input.
            String[] results = new String[number];
            for (int index = 0; index < results.length; index++) {
                int currentNumber = index + MINIMUM_POSITIVE_NUMBER;
                boolean isFizz = currentNumber % FIZZ_DIVISOR == ZERO;
                boolean isBuzz = currentNumber % BUZZ_DIVISOR == ZERO;

                if (isFizz && isBuzz) {
                    results[index] = "FizzBuzz";
                } else if (isFizz) {
                    results[index] = "Fizz";
                } else if (isBuzz) {
                    results[index] = "Buzz";
                } else {
                    results[index] = Integer.toString(currentNumber);
                }
            }

            // Display each stored result with its one-based position.
            for (int index = 0; index < results.length; index++) {
                System.out.println("Position " + (index + MINIMUM_POSITIVE_NUMBER)
                        + " = " + results[index]);
            }
        }
    }
}
