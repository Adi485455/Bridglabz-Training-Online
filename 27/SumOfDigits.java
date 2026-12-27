import java.util.Scanner;

public class SumOfDigits {
    private static final int ZERO = 0;
    private static final int BASE_TEN = 10;

    public static void main(String[] args) {
        // Create the input reader and request a non-negative integer.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a non-negative integer: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Enter an integer.");
                return;
            }
            int number = input.nextInt();

            // Reject negative values before extracting digits.
            if (number < ZERO) {
                System.err.println("Invalid number. Enter a non-negative integer.");
                return;
            }

            // Count the digits, treating zero as a one-digit number.
            int digitCount = ZERO;
            int remainingNumber = number;
            do {
                digitCount++;
                remainingNumber /= BASE_TEN;
            } while (remainingNumber > ZERO);

            // Save each digit in an array.
            int[] digits = new int[digitCount];
            remainingNumber = number;
            for (int index = ZERO; index < digits.length; index++) {
                digits[index] = remainingNumber % BASE_TEN;
                remainingNumber /= BASE_TEN;
            }

            // Add the digits and display their sum.
            int digitSum = ZERO;
            for (int index = ZERO; index < digits.length; index++) {
                digitSum += digits[index];
            }
            System.out.println("Sum of digits: " + digitSum);
        }
    }
}
