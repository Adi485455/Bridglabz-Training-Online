import java.util.Scanner;

public class BodyMassIndex {
    private static final int MINIMUM_PERSON_COUNT = 1;
    private static final int ZERO = 0;
    private static final double MINIMUM_MEASUREMENT = 0.0;
    private static final double UNDERWEIGHT_LIMIT = 18.5;
    private static final double NORMAL_LIMIT = 25.0;
    private static final double OVERWEIGHT_LIMIT = 40.0;
    private static final int WEIGHT_INDEX = 0;
    private static final int HEIGHT_INDEX = 1;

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

            // Allocate arrays for weights, heights, BMI values, and weight statuses.
            double[] weights = new double[personCount];
            double[] heights = new double[personCount];
            double[] bodyMassIndexes = new double[personCount];
            String[] weightStatuses = new String[personCount];

            // Read positive finite weight and height measurements for each person.
            for (int index = ZERO; index < weights.length; index++) {
                weights[index] = readPositiveMeasurement(input,
                        "Enter weight in kilograms for person " + (index + 1) + ": ");
                if (Double.isNaN(weights[index])) {
                    System.err.println("Input ended before all measurements were entered.");
                    return;
                }
                heights[index] = readPositiveMeasurement(input,
                        "Enter height in meters for person " + (index + 1) + ": ");
                if (Double.isNaN(heights[index])) {
                    System.err.println("Input ended before all measurements were entered.");
                    return;
                }
            }

            // Calculate each BMI and assign its category from the chart.
            for (int index = ZERO; index < bodyMassIndexes.length; index++) {
                bodyMassIndexes[index] = weights[index]
                        / (heights[index] * heights[index]);
                weightStatuses[index] = getWeightStatus(bodyMassIndexes[index]);
            }

            // Display every person's height, weight, BMI, and status.
            for (int index = ZERO; index < weights.length; index++) {
                System.out.println("Person " + (index + 1) + ": height = "
                        + heights[index] + " m, weight = " + weights[index]
                        + " kg, BMI = " + bodyMassIndexes[index]
                        + ", status = " + weightStatuses[index]);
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
