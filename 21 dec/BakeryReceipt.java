import java.util.Scanner;

public class BakeryReceipt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Loaves: ");
        int loaves = sc.nextInt();
        System.out.print("Butter Buns: ");
        int buns = sc.nextInt();

        double loafSubtotal = loaves * 40.00;
        double bunSubtotal = buns * 15.00;
        double carryBagFee = 5.00;
        double total = loafSubtotal + bunSubtotal + carryBagFee;

        System.out.printf("Bread Loaves (%d x Rs 40.00): Rs %.2f%n", loaves, loafSubtotal);
        System.out.printf("Butter Buns (%d x Rs 15.00) : Rs %.2f%n", buns, bunSubtotal);
        System.out.printf("Carry Bag Fee             : Rs %.2f%n", carryBagFee);
        System.out.printf("Total Payable             : Rs %.2f%n", total);
        sc.close();
    }
}

