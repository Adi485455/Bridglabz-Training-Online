public class HollowDiamondPrinter {
    public static void main(String[] args) {
        int halfHeight = 4;

        // Upper half (rows 1 to 4)
        for (int r = 1; r <= halfHeight; r++) {
            for (int s = 1; s <= halfHeight - r; s++) {
                System.out.print(" ");
            }
            for (int c = 1; c <= 2 * r - 1; c++) {
                if (c == 1 || c == 2 * r - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // Lower half (rows 3 down to 1)
        for (int r = halfHeight - 1; r >= 1; r--) {
            for (int s = 1; s <= halfHeight - r; s++) {
                System.out.print(" ");
            }
            for (int c = 1; c <= 2 * r - 1; c++) {
                if (c == 1 || c == 2 * r - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}