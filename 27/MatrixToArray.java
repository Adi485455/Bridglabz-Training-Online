import java.util.Scanner;

public class MatrixToArray {
    private static final int MINIMUM_DIMENSION = 1;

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

            // Ensure dimensions are positive and their product fits a one-dimensional array.
            long elementCount = (long) rowCount * columnCount;
            if (rowCount < MINIMUM_DIMENSION || columnCount < MINIMUM_DIMENSION
                    || elementCount > Integer.MAX_VALUE) {
                System.err.println("Invalid matrix dimensions.");
                return;
            }

            // Read the matrix elements.
            int[][] matrix = new int[rowCount][columnCount];
            for (int row = 0; row < matrix.length; row++) {
                for (int column = 0; column < matrix[row].length; column++) {
                    System.out.print("Enter value for row " + (row + 1)
                            + ", column " + (column + 1) + ": ");
                    if (!input.hasNextInt()) {
                        System.err.println("Invalid input. Enter an integer matrix element.");
                        return;
                    }
                    matrix[row][column] = input.nextInt();
                }
            }

            // Copy matrix values row by row into a single-dimensional array.
            int[] flattenedMatrix = new int[(int) elementCount];
            int flattenedIndex = 0;
            for (int row = 0; row < matrix.length; row++) {
                for (int column = 0; column < matrix[row].length; column++) {
                    flattenedMatrix[flattenedIndex] = matrix[row][column];
                    flattenedIndex++;
                }
            }

            // Display the flattened array.
            System.out.print("One-dimensional array: ");
            for (int index = 0; index < flattenedMatrix.length; index++) {
                System.out.print(flattenedMatrix[index] + " ");
            }
            System.out.println();
        }
    }
}
