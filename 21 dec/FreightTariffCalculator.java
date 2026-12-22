import java.util.Scanner;

public class FreightTariffCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Zone (N/S/E/W): ");
        char zone = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Hazardous (Yes/No): ");
        boolean hazardous = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Priority (Yes/No): ");
        boolean priority = sc.next().equalsIgnoreCase("Yes");

        double rate;
        switch (zone) {
            case 'N': rate = 12; break;

            case 'S': rate = 15; break;

            case 'E': rate = 18; break;

            case 'W': rate = 14; break;

            default:
                System.out.println("Invalid zone");
                return;
        }

        double baseCharge = weight * rate;
        double heavyFee = (weight > 50) ? baseCharge * 0.10 : 0.0;
        double hazardFee = hazardous ? 500.0 : 0.0;

        double total = baseCharge + heavyFee + hazardFee;
        if (priority) {
            total *= 1.25;
        }

        System.out.printf("Zone base charge : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy fee (10%%) : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard escort fee : Rs %.2f%n", hazardFee);
        System.out.printf("priority total : Rs %.2f%n", total);
    }
}