import java.util.Arrays;

public class RotateRackLeft {
    public static void main(String[] args) {
        int[] shelf = {10, 20, 30, 40, 50, 60};
        int k = 2;
        int n = shelf.length;

        k = k % n; // Effective shifts
        int[] updated = new int[n];

        for (int i = 0; i < n; i++) {
            updated[i] = shelf[(i + k) % n];
        }

        System.out.println("Updated Shelf: " + Arrays.toString(updated));
    }
}