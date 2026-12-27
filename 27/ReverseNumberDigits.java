import java.util.Scanner;

public class ReverseNumberDigits {
    private static final int ZERO = 0;
    private static final int CHARACTER_ZERO = '0';

    public static void main(String[] args) {
        // Create the input reader and request a non-negative whole number.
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

            // Store the digits in their original left-to-right order.
            String numberText = Long.toString(number);
            int[] digits = new int[numberText.length()];
            for (int index = ZERO; index < digits.length; index++) {
                digits[index] = numberText.charAt(index) - CHARACTER_ZERO;
            }

            // Copy the digits into a second array in reverse order.
            int[] reversedDigits = new int[digits.length];
            for (int index = ZERO; index < digits.length; index++) {
                reversedDigits[index] = digits[digits.length - 1 - index];
            }

            // Display the reversed digits as the reversed number.
            System.out.print("Reversed number: ");
            for (int index = ZERO; index < reversedDigits.length; index++) {
                System.out.print(reversedDigits[index]);
            }
            System.out.println();
        }
    }
}
