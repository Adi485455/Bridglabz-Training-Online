import java.util.ArrayList;
import java.util.Scanner;

public class PrimeBadgePrinter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // C++: cin

        System.out.print("Enter start of range: ");
        int start = sc.nextInt(); // C++: cin >> start;

        System.out.print("Enter end of range: ");
        int end = sc.nextInt();   // C++: cin >> end;

        ArrayList<Integer> primes = new ArrayList<>(); // C++: vector<int> primes;

        for (int num = start; num <= end; num++) {
            boolean isPrime = num >= 2;
            for (int d = 2; d * d <= num; d++) {
                if (num % d == 0) {
                    isPrime = false;
                    break; // Early divisor exit
                }
            }
            if (isPrime) {
                primes.add(num); // C++: primes.push_back(num);
            }
        }

        System.out.println("Primes (" + start + "-" + end + "): " + primes + " | Count: " + primes.size());
        sc.close();
    }
}