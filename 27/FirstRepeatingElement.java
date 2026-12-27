import java.util.Scanner;

public class FirstRepeatingElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of codes: ");
        int n = sc.nextInt();
        int[] codes = new int[n];

        System.out.print("Enter batch codes: ");
        for (int i = 0; i < n; i++) {
            codes[i] = sc.nextInt();
        }

        boolean found = false;

        outer: // Label lets 'break outer;' exit both nested loops
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (codes[i] == codes[j]) {
                    System.out.println("First Repeat Found: " + codes[i] + " (at Position " + (i + 1) + ")");
                    found = true;
                    break outer;
                }
            }
        }

        if (!found) {
            System.out.println("No repeating element found.");
        }

        sc.close();
    }
}