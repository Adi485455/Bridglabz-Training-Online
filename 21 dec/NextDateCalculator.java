import java.util.Scanner;

public class NextDateCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Current Date (dd-mm-yyyy): ");
        String[] parts = sc.next().split("-");

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        int daysInMonth;
        switch (month) {
            case 2:
                daysInMonth = leap ? 29 : 28;
                break;
            case 4: case 6: case 9: case 11:
                daysInMonth = 30;
                break;
            default:
                daysInMonth = 31;
        }

        day++;
        if (day > daysInMonth) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);
    }
}