import java.util.Scanner;

public class BodyMassIndexMatrix {
    private static final int MINIMUM_PERSON_COUNT = 1;
    private static final int ZERO = 0;
    private static final int WEIGHT_COLUMN = 0;
    private static final int HEIGHT_COLUMN = 1;
    private static final int BMI_COLUMN = 2;
    private static final int PERSON_DATA_COLUMN_COUNT = 3;
    private static final double MINIMUM_MEASUREMENT = 0.0;
    private static final double UNDERWEIGHT_LIMIT = 18.5;
    private static final double NORMAL_LIMIT = 25.0;
    private static final double OVERWEIGHT_LIMIT = 40.0;

    public static void main(String[] args) {
        // Create the input reader and request the number of people.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the number of people: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Enter an integer count.");
                return;
            }
            int personCount = input.nextInt();
            if (personCount < MINIMUM_PERSON_COUNT) {
                System.err.println("Invalid count. Enter at least one person.");
                return;
            }

            // Allocate a row for each person's weight, height, and BMI.
            double[][] personData = new double[personCount][PERSON_DATA_COLUMN_COUNT];
            String[] weightStatuses = new String[personCount];

            // Read positive finite weight and height measurements, retrying invalid entries.
            for (int personIndex = ZERO; personIndex < personData.length; personIndex++) {
                personData[personIndex][WEIGHT_COLUMN] = readPositiveMeasurement(input,
                        "Enter weight in kilograms for person " + (personIndex + 1) + ": ");
                if (Double.isNaN(personData[personIndex][WEIGHT_COLUMN])) {
                    System.err.println("Input ended before all measurements were entered.");
                    return;
                }
                personData[personIndex][HEIGHT_COLUMN] = readPositiveMeasurement(input,
                        "Enter height in meters for person " + (personIndex + 1) + ": ");
                if (Double.isNaN(personData[personIndex][HEIGHT_COLUMN])) {
                    System.err.println("Input ended before all measurements were entered.");
                    return;
                }
            }

            // Calculate BMI values and determine each person's weight status.
            for (int personIndex = ZERO; personIndex < personData.length; personIndex++) {
                double weight = personData[personIndex][WEIGHT_COLUMN];
                double height = personData[personIndex][HEIGHT_COLUMN];
                personData[personIndex][BMI_COLUMN] = weight / (height * height);
                weightStatuses[personIndex] = getWeightStatus(
                        personData[personIndex][BMI_COLUMN]);
            }

            // Display each person's height, weight, BMI, and status.
            for (int personIndex = ZERO; personIndex < personData.length; personIndex++) {
                System.out.println("Person " + (personIndex + 1) + ": height = "
                        + personData[personIndex][HEIGHT_COLUMN] + " m, weight = "
                        + personData[personIndex][WEIGHT_COLUMN] + " kg, BMI = "
                        + personData[personIndex][BMI_COLUMN] + ", status = "
                        + weightStatuses[personIndex]);
            }
        }
    }

    private static double readPositiveMeasurement(Scanner input, String prompt) {
        // Repeat the prompt until a finite positive measurement is entered.
        while (true) {
            System.out.print(prompt);
            if (!input.hasNext()) {
                return Double.NaN;
            }
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Enter a numeric measurement.");
                input.next();
                continue;
            }
            double value = input.nextDouble();
            if (!Double.isFinite(value) || value <= MINIMUM_MEASUREMENT) {
                System.err.println("Invalid measurement. Enter a finite positive value.");
                continue;
            }
            return value;
        }
    }

    private static String getWeightStatus(double bodyMassIndex) {
        // Map the BMI value to the categories specified in the practice chart.
        if (bodyMassIndex < UNDERWEIGHT_LIMIT) {
            return "Underweight";
        }
        if (bodyMassIndex < NORMAL_LIMIT) {
            return "Normal";
        }
        if (bodyMassIndex < OVERWEIGHT_LIMIT) {
            return "Overweight";
        }
        return "Obese";
    }
}
