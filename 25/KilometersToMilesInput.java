import java.util.Scanner;

class KilometersToMilesInput {
    public static void main(String[] args) {
        double kilometersPerMile = 1.6;
        Scanner input = new Scanner(System.in);
        double kilometers = input.nextDouble();
        double miles = kilometers / kilometersPerMile;

        System.out.println("The total miles is " + miles + " mile for the given " + kilometers + " km");
        input.close();
    }
}
