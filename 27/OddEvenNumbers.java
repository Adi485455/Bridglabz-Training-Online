import java.util.Arrays;
import java.util.Scanner;

public class OddEvenNumbers {
    private static final int MINIMUM_NATURAL_NUMBER = 1;
    private static final int ZERO = 0;
    private static final int TWO = 2;

    public static void main(String[] args) {
        // Create the input reader and request the upper bound.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a natural number: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Enter an integer.");
                return;
            }
            int number = input.nextInt();

            // Reject values outside the natural-number range.
            if (number < MINIMUM_NATURAL_NUMBER) {
                System.err.println("Invalid number. Enter a positive integer.");
                return;
            }

            // Allocate arrays with enough capacity and initialize their used lengths.
            int arrayCapacity = number / TWO + 1;
            int[] oddNumbers = new int[arrayCapacity];
            int[] evenNumbers = new int[arrayCapacity];
            int oddIndex = ZERO;
            int evenIndex = ZERO;

            // Store each value in the matching odd or even array.
            for (int currentNumber = MINIMUM_NATURAL_NUMBER;
                    currentNumber <= number; currentNumber++) {
                if (currentNumber % TWO == ZERO) {
                    evenNumbers[evenIndex] = currentNumber;
                    evenIndex++;
                } else {
                    oddNumbers[oddIndex] = currentNumber;
                    oddIndex++;
                }
                if (currentNumber == number) {
                    break;
                }
            }

            // Trim unused capacity and display both arrays.
            int[] storedOddNumbers = Arrays.copyOf(oddNumbers, oddIndex);
            int[] storedEvenNumbers = Arrays.copyOf(evenNumbers, evenIndex);
            System.out.println("Odd numbers: " + Arrays.toString(storedOddNumbers));
            System.out.println("Even numbers: " + Arrays.toString(storedEvenNumbers));
        }
    }
}
