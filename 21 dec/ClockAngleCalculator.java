import java.util.Scanner;

public class ClockAngleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour and minute: ");
        int h = sc.nextInt();
        int m = sc.nextInt();

        double angle = Math.abs((h % 12) * 30 + m * 0.5 - m * 6);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n", h, m, angle);
    }
}