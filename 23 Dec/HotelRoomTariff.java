import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Room ('S', 'D', 'U'): ");
        char room = sc.next().toUpperCase().charAt(0);

        System.out.print("Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (Yes/No): ");
        boolean isPeak = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Weekend (Yes/No): ");
        boolean isWeekend = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Breakfast (Yes/No): ");
        boolean hasBreakfast = sc.next().equalsIgnoreCase("Yes");

        double baseRate;
        switch (room) {
            case 'S':
                baseRate = 2500.0;
                break;
            case 'D':
                baseRate = 4000.0;
                break;
            case 'U':
                baseRate = 7000.0;
                break;
            default:
                System.out.println("Invalid room type.");
                sc.close();
                return;
        }

        double nightlyRate = isPeak ? baseRate * 1.25 : baseRate;
        if (isWeekend) nightlyRate += 500.0;
        if (hasBreakfast) nightlyRate += 350.0;

        double totalBill = nightlyRate * nights;

        System.out.printf("Nightly Rate: Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalBill);

        sc.close();
    }
}