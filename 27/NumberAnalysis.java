import java.util.Scanner;

public class NumberAnalysis {
    private static final int NUMBER_COUNT = 5;
    private static final int ZERO = 0;
    private static final int TWO = 2;

    public static void main(String[] args) {
        // Create the input reader and allocate storage for five integers.
        try (Scanner input = new Scanner(System.in)) {
            int[] numbers = new int[NUMBER_COUNT];

            // Read all numbers, reporting invalid input and ending the program if needed.
            for (int index = 0; index < numbers.length; index++) {
                System.out.print("Enter number " + (index + 1) + ": ");
                if (!input.hasNextInt()) {
                    System.err.println("Invalid input. Enter an integer.");
                    return;
                }
                numbers[index] = input.nextInt();
            }

            // Classify each number and check parity for positive values.
            for (int index = 0; index < numbers.length; index++) {
                int number = numbers[index];
                if (number > ZERO) {
                    if (number % TWO == ZERO) {
                        System.out.println(number + " is positive and even.");
                    } else {
                        System.out.println(number + " is positive and odd.");
                    }
                } else if (number < ZERO) {
                    System.out.println(number + " is negative.");
                } else {
                    System.out.println(number + " is zero.");
                }
            }

            // Compare the first and last values.
            int firstNumber = numbers[0];
            int lastNumber = numbers[numbers.length - 1];
            if (firstNumber == lastNumber) {
                System.out.println("The first and last numbers are equal.");
            } else if (firstNumber > lastNumber) {
                System.out.println("The first number is greater than the last number.");
            } else {
                System.out.println("The first number is less than the last number.");
            }
        }
    }
}
