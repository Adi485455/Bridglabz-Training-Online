import java.util.Scanner;

public class MultiplicationTableSixToNine {
    private static final int TABLE_START = 6;
    private static final int TABLE_END = 9;

    public static void main(String[] args) {
        // Create the input reader and get the number for the table.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Enter an integer.");
                return;
            }
            int number = input.nextInt();

            // Calculate and store the results for multipliers six through nine.
            int tableLength = TABLE_END - TABLE_START + 1;
            int[] multiplicationResults = new int[tableLength];
            for (int index = 0; index < multiplicationResults.length; index++) {
                int multiplier = TABLE_START + index;
                multiplicationResults[index] = number * multiplier;
            }

            // Display the requested part of the multiplication table.
            for (int index = 0; index < multiplicationResults.length; index++) {
                int multiplier = TABLE_START + index;
                System.out.println(number + " * " + multiplier + " = "
                        + multiplicationResults[index]);
            }
        }
    }
}
