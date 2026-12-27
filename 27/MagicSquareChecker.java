import java.util.Scanner;

public class MagicSquareChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // C++: cin

        int n = 3;
        int[][] grid = new int[n][n];
        System.out.println("Enter 3x3 grid elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();   // C++: cin >> grid[i][j];
            }
        }

        // Target sum from Row 1 (index 0)
        int target = 0;
        for (int c = 0; c < n; c++) {
            target += grid[0][c];
        }

        boolean isMagic = true;              // C++: bool isMagic = true;

        // Check all rows and columns
        for (int i = 0; i < n && isMagic; i++) {
            int rowSum = 0;
            int colSum = 0;
            for (int j = 0; j < n; j++) {
                rowSum += grid[i][j];
                colSum += grid[j][i];
            }
            if (rowSum != target || colSum != target) {
                isMagic = false;
            }
        }

        // Check both diagonals if still valid
        if (isMagic) {
            int diag1 = 0, diag2 = 0;
            for (int i = 0; i < n; i++) {
                diag1 += grid[i][i];
                diag2 += grid[i][n - 1 - i];
            }
            if (diag1 != target || diag2 != target) {
                isMagic = false;
            }
        }

        if (isMagic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Not Magic");
        }

        sc.close();
    }
}