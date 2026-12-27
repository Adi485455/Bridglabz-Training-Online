import java.util.Scanner;

public class DigitFrequency {
    private static final int DIGIT_COUNT = 10;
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

            // Convert the number to a digit array and initialize frequency counts.
            String numberText = Long.toString(number);
            int[] digits = new int[numberText.length()];
            int[] digitFrequencies = new int[DIGIT_COUNT];
            for (int index = ZERO; index < digits.length; index++) {
                digits[index] = numberText.charAt(index) - CHARACTER_ZERO;
            }

            // Count how often each digit occurs in the input.
            for (int index = ZERO; index < digits.length; index++) {
                digitFrequencies[digits[index]]++;
            }

            // Display each digit that appears and its frequency.
            for (int digit = ZERO; digit < digitFrequencies.length; digit++) {
                if (digitFrequencies[digit] > ZERO) {
                    System.out.println(digit + " occurs " + digitFrequencies[digit]
                            + (digitFrequencies[digit] == 1 ? " time." : " times."));
                }
            }
        }
    }
}
