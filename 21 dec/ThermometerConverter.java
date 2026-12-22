import java.util.Scanner;

public class ThermometerConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Measured Temperature (C): ");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

        String status;
        if (celsius >= 37.5) {
            status = "Fever Alert";
        } else {
            status = "Normal Reading";
        }

        System.out.printf("Celsius   : %.2f C%n", celsius);
        System.out.printf("Fahrenheit: %.2f F%n", fahrenheit);
        System.out.println("Status    : " + status);
        sc.close();
    }
}
