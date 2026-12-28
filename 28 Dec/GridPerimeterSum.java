public class GridPerimeterSum {
    public static void main(String[] args) {
        int[][] grid = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

        int rows = grid.length;
        int cols = grid[0].length;
        int borderSum = 0;
        int interiorSum = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (r == 0 || r == rows - 1 || c == 0 || c == cols - 1) {
                    borderSum += grid[r][c];
                } else {
                    interiorSum += grid[r][c];
                }
            }
        }

        System.out.println("Outer Border Sum: " + borderSum);
        System.out.println("Interior Sum: " + interiorSum);
    }
}