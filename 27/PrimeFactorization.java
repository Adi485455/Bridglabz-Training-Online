import java.util.ArrayList;
import java.util.Scanner;

public class PrimeFactorization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);          // C++: cin is built-in

        System.out.print("Enter a number: ");
        int original = sc.nextInt();                  // C++: cin >> original;
        int n = original;

        ArrayList<Integer> factors = new ArrayList<>(); // C++: vector<int> factors;

        // Step 1 & 2: Divide out factors repeatedly up to sqrt(n)
        for (int d = 2; d * d <= n; d++) {
            while (n % d == 0) {
                factors.add(d);                       // C++: factors.push_back(d);
                n /= d;
            }
        }

        // Step 3: Add any remaining prime factor > sqrt(original)
        if (n > 1) {
            factors.add(n);
        }

        System.out.println("Prime Factors of " + original + ": " + factors);
        sc.close();
    }
}