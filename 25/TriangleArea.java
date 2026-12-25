import java.util.Scanner;

class TriangleArea {
    public static void main(String[] args) {
        double centimetersPerInch = 2.54;
        double squareCentimetersPerSquareInch = centimetersPerInch * centimetersPerInch;
        double triangleAreaFactor = 0.5;
        Scanner input = new Scanner(System.in);
        double baseInches = input.nextDouble();
        double heightInches = input.nextDouble();
        double areaSquareInches = triangleAreaFactor * baseInches * heightInches;
        double areaSquareCentimeters = areaSquareInches * squareCentimetersPerSquareInch;

        System.out.println("The triangle area is " + areaSquareInches + " square inches and "
                + areaSquareCentimeters + " square centimeters");
        input.close();
    }
}
