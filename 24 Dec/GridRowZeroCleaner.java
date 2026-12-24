import java.util.Arrays;

public class GridRowZeroCleaner {
    public static void main(String[] args) {
        int[][] grid = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        int rows = grid.length;
        int cols = grid[0].length;
        boolean[] zeroRow = new boolean[rows];
        boolean[] zeroCol = new boolean[cols];

        // Pass 1: Record which rows and columns originally contain 0
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 0) {
                    zeroRow[i] = true;
                    zeroCol[j] = true;
                }
            }
        }

        // Pass 2: Zero out marked rows and columns
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (zeroRow[i] || zeroCol[j]) {
                    grid[i][j] = 0;
                }
            }
        }

        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }
    }
}