import java.util.Arrays;

public class RotateFloorPlan {
    public static void main(String[] args) {
        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int n = grid.length;

        // Step 1: Transpose across main diagonal
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = grid[i][j]; // C++: swap(grid[i][j], grid[j][i]);
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }

        // Step 2: Reverse each row left-to-right
        for (int i = 0; i < n; i++) {
            int left = 0, right = n - 1;
            while (left < right) {
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
                left++;
                right--;
            }
        }

        System.out.println("Rotated 90 Clockwise:");
        for (int[] row : grid) {
            System.out.println(Arrays.toString(row));
        }
    }
}