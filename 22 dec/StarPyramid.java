public class StarPyramid {
    public static void main(String[] args) {
        int height = 4;

        for (int r = 1; r <= height; r++) {

            for (int s = 1; s <= height - r; s++) {
                System.out.print(" ");
            }

            for (int st = 1; st <= 2 * r - 1; st++) {
                System.out.print("*");
            }
            System.out.println(); 
        }
    }
}