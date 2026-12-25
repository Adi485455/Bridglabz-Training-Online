import java.util.Scanner;

class FeetToYardsAndMiles {
    public static void main(String[] args) {
        int feetPerYard = 3;
        int yardsPerMile = 1760;
        Scanner input = new Scanner(System.in);
        double distanceInFeet = input.nextDouble();
        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;

        System.out.println("The distance is " + distanceInYards + " yards and "
                + distanceInMiles + " miles");
        input.close();
    }
}
