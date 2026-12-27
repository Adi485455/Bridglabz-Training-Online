import java.util.Scanner;

public class PositiveNumbersSum {
    private static final int MAXIMUM_COUNT = 10;
    private static final double STOP_VALUE = 0.0;
    private static final double INITIAL_TOTAL = 0.0;

    public static void main(String[] args) {
        // Create the input reader, storage, and count of accepted values.
        try (Scanner input = new Scanner(System.in)) {
            double[] positiveNumbers = new double[MAXIMUM_COUNT];
            int numberCount = 0;

            // Read positive values until the user enters a non-positive value or storage is full.
            while (numberCount < positiveNumbers.length) {
                System.out.print("Enter a positive number (0 or negative to stop): ");
                if (!input.hasNextDouble()) {
                    System.err.println("Invalid input. Enter a number.");
                    return;
                }
                double enteredNumber = input.nextDouble();
                if (enteredNumber <= STOP_VALUE) {
                    break;
                }
                positiveNumbers[numberCount] = enteredNumber;
                numberCount++;
            }

            // Display accepted values and calculate their total.
            double total = INITIAL_TOTAL;
            System.out.println("Entered positive numbers:");
            for (int index = 0; index < numberCount; index++) {
                System.out.println(positiveNumbers[index]);
                total += positiveNumbers[index];
            }

            // Display the sum of the accepted values.
            System.out.println("Sum: " + total);
        }
    }
}
