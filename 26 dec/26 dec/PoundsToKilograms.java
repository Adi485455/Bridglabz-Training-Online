import java.util.Scanner;

class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightInPounds = input.nextDouble();

        // Using the conversion factor from the problem hint: 1 pound = 2.2 kg
        double poundsToKgFactor = 2.2;
        double weightInKg = weightInPounds * poundsToKgFactor;

        System.out.println(
            "The weight of the person in pound is " + weightInPounds +
            " and in kg is " + weightInKg
        );
        input.close();
    }
}
