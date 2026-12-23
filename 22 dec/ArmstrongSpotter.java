import java.util.Scanner;

public class ArmstrongSpotter{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take the number input

        System.out.print("Enter a number: ");
        int original = sc.nextInt();
// Caculate the number of digits
        int digits = 0;
        int temp = original;
        if (temp == 0) {
            digits = 1;
        } else {
            while (temp > 0) {
                digits++;
                temp /= 10;
            }
        }
// Main Armstrong calculation code snippet

        temp = original;
        int sum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            sum += (int) Math.round(Math.pow(digit, digits));
            temp /= 10;
        }


        if (sum == original) {
            System.out.println(original + " -> Special Match");
        } else {
            System.out.println(original + " -> Regular");
        }

        sc.close();
    }
}