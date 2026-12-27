import java.util.Scanner;

public class BankDepositFilter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // C++: cin is built-in

        System.out.print("Enter number of deposits: ");
        int n = sc.nextInt();                // C++: cin >> n;

        int[] deposits = new int[n];         // C++: vector<int> deposits(n);
        System.out.print("Enter deposit amounts: ");
        for (int i = 0; i < n; i++) {
            deposits[i] = sc.nextInt();      // C++: cin >> deposits[i];
        }

        int total = 0;

        for (int amount : deposits) {        // C++: for (int amount : deposits)
            if (amount == 0) {
                System.out.println("Skipped canceled slip");
                continue;                    // Skips rest of this iteration
            }
            if (amount == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;                       // Stops the loop completely
            }
            total += amount;
        }

        System.out.println("Audited Valid Total: Rs " + total);
        sc.close();
    }
}