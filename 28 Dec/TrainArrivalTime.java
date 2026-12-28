import java.util.Scanner;

public class TrainArrivalTime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour (0-23): ");
        int hour = sc.nextInt();

        System.out.print("Enter departure minute (0-59): ");
        int minute = sc.nextInt();

        System.out.print("Enter travel duration (minutes): ");
        int duration = sc.nextInt();

        int totalMinutes = (hour * 60 + minute) + duration;
        int daysAhead = totalMinutes / 1440;
        int remMinutes = totalMinutes % 1440;

        int arrHour = remMinutes / 60;
        int arrMin = remMinutes % 60;

        if (daysAhead > 0) {
            System.out.printf("Arrival Time: %02d:%02d (+%d day)%n", arrHour, arrMin, daysAhead);
        } else {
            System.out.printf("Arrival Time: %02d:%02d%n", arrHour, arrMin);
        }

        sc.close();
    }
}