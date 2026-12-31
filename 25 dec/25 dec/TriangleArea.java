import java.util.Scanner;

class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base of the triangle (in inches): ");
        double base = input.nextDouble();

        System.out.print("Enter height of the triangle (in inches): ");
        double height = input.nextDouble();

        double cmPerInch = 2.54;
        double areaSqInches = 0.5 * base * height;
        double areaSqCm = areaSqInches * cmPerInch * cmPerInch;

        System.out.println(
            "The area of the triangle in square inches is " + areaSqInches +
            " and in square centimeters is " + areaSqCm
        );
        input.close();
    }
}
