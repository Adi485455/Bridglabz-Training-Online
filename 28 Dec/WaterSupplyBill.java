import java.util.Scanner;

public class WaterSupplyBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // C++: cin

        System.out.print("Enter water usage (kL): ");
        double usage = sc.nextDouble();

        double usageCharge = 0.0;
        if (usage <= 20) {
            usageCharge = usage * 15.0;
        } else if (usage <= 50) {
            usageCharge = (20 * 15.0) + ((usage - 20) * 28.0);
        } else {
            usageCharge = (20 * 15.0) + (30 * 28.0) + ((usage - 50) * 42.0);
        }

        double total = usageCharge;
        if (usage < 15) {
            double rebate = 100.0;
            total = Math.max(0.0, usageCharge - rebate);
            System.out.printf("usage-charge: Rs %.2f | Rebate: Rs %.2f | Total: Rs %.2f%n",
                    usageCharge, rebate, total);
        } else if (usage > 60) {
            double levy = usageCharge * 0.12;
            total = usageCharge + levy;
            System.out.printf("usage Charge: Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f%n",
                    usageCharge, levy, total);
        } else {
            System.out.printf("usage-charge: Rs %.2f | Total: Rs %.2f%n", usageCharge, total);
        }
    }
}