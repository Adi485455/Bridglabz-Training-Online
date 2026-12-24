import java.util.ArrayList;

public class SpiralWarehouseWalk {
    public static void main(String[] args) {
        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int top = 0, bottom = grid.length - 1;
        int left = 0, right = grid[0].length - 1;
        ArrayList<Integer> spiral = new ArrayList<>(); // C++: vector<int> spiral;

        while (top <= bottom && left <= right) {
            // 1. Top row: left to right
            for (int c = left; c <= right; c++) {
                spiral.add(grid[top][c]);
            }
            top++;

            // 2. Right column: top to bottom
            for (int r = top; r <= bottom; r++) {
                spiral.add(grid[r][right]);
            }
            right--;

            // 3. Bottom row: right to left
            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    spiral.add(grid[bottom][c]);
                }
                bottom--;
            }

            // 4. Left column: bottom to top
            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    spiral.add(grid[r][left]);
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + spiral);
    }
}