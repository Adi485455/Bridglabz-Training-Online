import java.util.Scanner;

class SquareSide {
    public static void main(String[] args) {
        int sidesPerSquare = 4;
        Scanner input = new Scanner(System.in);
        double perimeter = input.nextDouble();
        double sideLength = perimeter / sidesPerSquare;

        System.out.println("The length of the side is " + sideLength
                + " whose perimeter is " + perimeter);
        input.close();
    }
}
