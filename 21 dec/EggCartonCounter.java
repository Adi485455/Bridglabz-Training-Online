import java.util.Scanner;

public class EggCartonCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Total Eggs Collected: ");
        int totalEggs = sc.nextInt();

        int fullTrays = totalEggs / 12;
        int leftoverEggs = totalEggs % 12;

        System.out.println("Total Eggs    : " + totalEggs);
        System.out.println("Full Trays(12): " + fullTrays);
        System.out.println("Leftover Eggs : " + leftoverEggs);
        sc.close();
    }
}
