import java.util.Scanner;

class SquareSideFromPerimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the perimeter of the square: ");
        double perimeter = input.nextDouble();

        int sidesInSquare = 4;
        double side = perimeter / sidesInSquare;

        System.out.println(
            "The length of the side is " + side +
            " whose perimeter is " + perimeter
        );
        input.close();
    }
}
