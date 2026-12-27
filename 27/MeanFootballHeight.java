import java.util.Scanner;

public class MeanFootballHeight {
    private static final int PLAYER_COUNT = 11;
    private static final double MINIMUM_HEIGHT = 0.0;
    private static final double INITIAL_TOTAL = 0.0;

    public static void main(String[] args) {
        // Create the input reader and storage for the team's player heights.
        try (Scanner input = new Scanner(System.in)) {
            double[] heights = new double[PLAYER_COUNT];

            // Read and validate a positive, finite height for each player.
            for (int index = 0; index < heights.length; index++) {
                System.out.print("Enter height of player " + (index + 1) + ": ");
                if (!input.hasNextDouble()) {
                    System.err.println("Invalid input. Enter a numeric height.");
                    return;
                }
                double height = input.nextDouble();
                if (!Double.isFinite(height) || height <= MINIMUM_HEIGHT) {
                    System.err.println("Invalid height. Enter a finite positive value.");
                    return;
                }
                heights[index] = height;
            }

            // Add all heights and calculate the team's mean height.
            double heightTotal = INITIAL_TOTAL;
            for (int index = 0; index < heights.length; index++) {
                heightTotal += heights[index];
            }
            double meanHeight = heightTotal / heights.length;

            // Display the mean height.
            System.out.println("Mean player height: " + meanHeight);
        }
    }
}
