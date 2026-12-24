public class SaddlePointSpotter {
    public static void main(String[] args) {
        int[][] grid = {
                {3, 7, 8},
                {9, 11, 13},
                {15, 16, 17}
        };
        int rows = grid.length;
        int cols = grid[0].length;
        boolean found = false;

        for (int i = 0; i < rows; i++) {
            // Find minimum element in the current row
            int rowMin = grid[i][0];
            int minCol = 0;
            for (int j = 1; j < cols; j++) {
                if (grid[i][j] < rowMin) {
                    rowMin = grid[i][j];
                    minCol = j;
                }
            }

            // Check if rowMin is the maximum in its column (minCol)
            boolean isColMax = true;
            for (int k = 0; k < rows; k++) {
                if (grid[k][minCol] > rowMin) {
                    isColMax = false;
                    break;
                }
            }

            if (isColMax) {
                System.out.println("Saddle Point: " + rowMin + " at (Row " + (i + 1) + ", Col " + (minCol + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point found.");
        }
    }
}