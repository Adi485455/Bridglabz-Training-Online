import java.util.Scanner;

public class YoungestTallestFriends {
    private static final int FRIEND_COUNT = 3;
    private static final int ZERO = 0;
    private static final String[] FRIEND_NAMES = {"Amar", "Akbar", "Anthony"};

    public static void main(String[] args) {
        // Create the input reader and storage for the friends' ages and heights.
        try (Scanner input = new Scanner(System.in)) {
            int[] ages = new int[FRIEND_COUNT];
            double[] heights = new double[FRIEND_COUNT];

            // Read a non-negative age and positive finite height for each friend.
            for (int index = ZERO; index < ages.length; index++) {
                System.out.print("Enter age for " + FRIEND_NAMES[index] + ": ");
                if (!input.hasNextInt()) {
                    System.err.println("Invalid input. Enter an integer age.");
                    return;
                }
                ages[index] = input.nextInt();
                if (ages[index] < ZERO) {
                    System.err.println("Invalid age. Age cannot be negative.");
                    return;
                }

                System.out.print("Enter height for " + FRIEND_NAMES[index] + ": ");
                if (!input.hasNextDouble()) {
                    System.err.println("Invalid input. Enter a numeric height.");
                    return;
                }
                heights[index] = input.nextDouble();
                if (!Double.isFinite(heights[index]) || heights[index] <= ZERO) {
                    System.err.println("Invalid height. Enter a finite positive value.");
                    return;
                }
            }

            // Find the indices of the youngest and tallest friends.
            int youngestIndex = ZERO;
            int tallestIndex = ZERO;
            for (int index = ZERO; index < ages.length; index++) {
                if (ages[index] < ages[youngestIndex]) {
                    youngestIndex = index;
                }
                if (heights[index] > heights[tallestIndex]) {
                    tallestIndex = index;
                }
            }

            // Display the youngest and tallest friends.
            System.out.println("Youngest friend: " + FRIEND_NAMES[youngestIndex]
                    + " (age " + ages[youngestIndex] + ")");
            System.out.println("Tallest friend: " + FRIEND_NAMES[tallestIndex]
                    + " (height " + heights[tallestIndex] + ")");
        }
    }
}
