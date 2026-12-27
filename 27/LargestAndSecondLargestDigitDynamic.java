import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

public class LargestAndSecondLargestDigitDynamic {
    private static final int INITIAL_DIGIT_CAPACITY = 10;
    private static final int CAPACITY_INCREMENT = 10;
    private static final int ZERO = 0;
    private static final int BASE_TEN = 10;
    private static final BigInteger BIG_INTEGER_ZERO = BigInteger.ZERO;
    private static final BigInteger BIG_INTEGER_TEN = BigInteger.TEN;

    public static void main(String[] args) {
        // Create the input reader and request a non-negative whole number.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a non-negative integer: ");
            if (!input.hasNextBigInteger()) {
                System.err.println("Invalid input. Enter a non-negative integer.");
                return;
            }
            BigInteger number = input.nextBigInteger();
            if (number.signum() < ZERO) {
                System.err.println("Invalid number. Enter a non-negative integer.");
                return;
            }

            // Store every digit, increasing array capacity by the specified increment as needed.
            int[] digits = new int[INITIAL_DIGIT_CAPACITY];
            int digitCount = ZERO;
            BigInteger remainingNumber = number;
            do {
                if (digitCount == digits.length) {
                    int newCapacity = digits.length + CAPACITY_INCREMENT;
                    if (newCapacity < digits.length) {
                        System.err.println("The number contains too many digits to store.");
                        return;
                    }
                    digits = Arrays.copyOf(digits, newCapacity);
                }
                BigInteger[] quotientAndRemainder = remainingNumber
                        .divideAndRemainder(BIG_INTEGER_TEN);
                digits[digitCount] = quotientAndRemainder[1].intValue();
                digitCount++;
                remainingNumber = quotientAndRemainder[ZERO];
            } while (remainingNumber.compareTo(BIG_INTEGER_ZERO) > ZERO);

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
