import java.util.Scanner;

public class MatrixSum {
    private static final int MINIMUM_DIMENSION = 1;
    private static final long ZERO = 0L;

    public static void main(String[] args) {
        // Create the input reader and request matrix dimensions.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the number of rows: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Enter an integer row count.");
                return;
            }
            int rowCount = input.nextInt();

            System.out.print("Enter the number of columns: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Enter an integer column count.");
                return;
            }
            int columnCount = input.nextInt();

            // Ensure the dimensions are positive and their product fits an array.
            if (rowCount < MINIMUM_DIMENSION || columnCount < MINIMUM_DIMENSION
                    || (long) rowCount * columnCount > Integer.MAX_VALUE) {
                System.err.println("Invalid matrix dimensions.");
                return;
            }

            // Read each matrix element and add it to the running sum.
            int[][] matrix = new int[rowCount][columnCount];
            long elementSum = ZERO;
            for (int row = 0; row < matrix.length; row++) {
                for (int column = 0; column < matrix[row].length; column++) {
                    System.out.print("Enter value for row " + (row + 1)
                            + ", column " + (column + 1) + ": ");
                    if (!input.hasNextInt()) {
                        System.err.println("Invalid input. Enter an integer matrix element.");
                        return;
                    }
                    matrix[row][column] = input.nextInt();
                    elementSum += matrix[row][column];
                }
            }

            // Display the matrix followed by the sum of its elements.
            System.out.println("Matrix:");
            for (int row = 0; row < matrix.length; row++) {
                for (int column = 0; column < matrix[row].length; column++) {
                    System.out.print(matrix[row][column] + " ");
                }
                System.out.println();
            }
            System.out.println("Sum of matrix elements: " + elementSum);
        }
    }
}
