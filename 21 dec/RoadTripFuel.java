import java.util.Scanner;

public class RoadTripFuel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Distance (km): ");
        double distance = sc.nextDouble();
        System.out.print("Mileage (km/L): ");
        double mileage = sc.nextDouble();
        System.out.print("Petrol Price (Rs/L): ");
        double price = sc.nextDouble();
        System.out.print("Friends: ");
        int friends = sc.nextInt();

        double litersNeeded = distance / mileage;
        double totalCost = litersNeeded * price;
        double sharePerHead = totalCost / friends;

        System.out.printf("Fuel Needed    : %.2f L%n", litersNeeded);
        System.out.printf("Total Fuel Cost: Rs %.2f%n", totalCost);
        System.out.printf("Share Per Head : Rs %.2f%n", sharePerHead);
        sc.close();
    }
}
