import java.util.Scanner;

public class LargestAndSecondLargestDigit {
    private static final int MAXIMUM_DIGIT_COUNT = 10;
    private static final int ZERO = 0;
    private static final int BASE_TEN = 10;

    public static void main(String[] args) {
        // Create the input reader and request a non-negative integer.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a non-negative integer: ");
            if (!input.hasNextLong()) {
                System.err.println("Invalid input. Enter a non-negative integer.");
                return;
            }
            long number = input.nextLong();
            if (number < ZERO) {
                System.err.println("Invalid number. Enter a non-negative integer.");
                return;
            }

            // Store up to the initial maximum number of digits.
            int[] digits = new int[MAXIMUM_DIGIT_COUNT];
            int digitCount = ZERO;
            long remainingNumber = number;
            do {
                if (digitCount == digits.length) {
                    break;
                }
                digits[digitCount] = (int) (remainingNumber % BASE_TEN);
                digitCount++;
                remainingNumber /= BASE_TEN;
            } while (remainingNumber > ZERO);

            // Find the largest digit and the largest distinct digit below it.
            int largestDigit = ZERO;
            int secondLargestDigit = ZERO;
            boolean hasLargestDigit = false;
            boolean hasSecondLargestDigit = false;
            for (int index = ZERO; index < digitCount; index++) {
                int digit = digits[index];
                if (!hasLargestDigit || digit > largestDigit) {
                    if (hasLargestDigit && digit != largestDigit) {
                        secondLargestDigit = largestDigit;
                        hasSecondLargestDigit = true;
                    }
                    largestDigit = digit;
                    hasLargestDigit = true;
                } else if (digit < largestDigit
                        && (!hasSecondLargestDigit || digit > secondLargestDigit)) {
                    secondLargestDigit = digit;
                    hasSecondLargestDigit = true;
                }
            }

            // Display the largest digit and the second-largest distinct digit if present.
            System.out.println("Largest digit: " + largestDigit);
            if (hasSecondLargestDigit) {
                System.out.println("Second-largest distinct digit: " + secondLargestDigit);
            } else {
                System.out.println("There is no second-largest distinct digit.");
            }
        }
    }
}
