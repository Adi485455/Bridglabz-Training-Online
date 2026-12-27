import java.util.Scanner;

public class MultiplicationTable {
    private static final int TABLE_START = 1;
    private static final int TABLE_END = 10;

    public static void main(String[] args) {
        // Create the input reader and get the number for the table.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Enter an integer.");
                return;
            }
            int number = input.nextInt();

            // Calculate and store each result from one through ten.
            int tableLength = TABLE_END - TABLE_START + 1;
            int[] multiplicationResults = new int[tableLength];
            for (int index = 0; index < multiplicationResults.length; index++) {
                int multiplier = TABLE_START + index;
                multiplicationResults[index] = number * multiplier;
            }

            // Display the multiplication table.
            for (int index = 0; index < multiplicationResults.length; index++) {
                int multiplier = TABLE_START + index;
                System.out.println(number + " * " + multiplier + " = "
                        + multiplicationResults[index]);
            }
        }
    }
}
