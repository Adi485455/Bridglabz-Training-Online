import java.util.Scanner;

public class EmployeeBonus {
    private static final int EMPLOYEE_COUNT = 10;
    private static final double ZERO = 0.0;
    private static final double BONUS_SERVICE_THRESHOLD = 5.0;
    private static final double LONG_SERVICE_BONUS_RATE = 0.05;
    private static final double STANDARD_BONUS_RATE = 0.02;

    public static void main(String[] args) {
        // Create the input reader and arrays for employee compensation data.
        try (Scanner input = new Scanner(System.in)) {
            double[] salaries = new double[EMPLOYEE_COUNT];
            double[] serviceYears = new double[EMPLOYEE_COUNT];
            double[] bonuses = new double[EMPLOYEE_COUNT];
            double[] newSalaries = new double[EMPLOYEE_COUNT];

            // Read a valid salary and service duration for every employee.
            for (int index = 0; index < salaries.length; index++) {
                salaries[index] = readNonNegativeValue(input,
                        "Enter salary for employee " + (index + 1) + ": ");
                if (Double.isNaN(salaries[index])) {
                    System.err.println("Input ended before all employee data was entered.");
                    return;
                }
                serviceYears[index] = readNonNegativeValue(input,
                        "Enter years of service for employee " + (index + 1) + ": ");
                if (Double.isNaN(serviceYears[index])) {
                    System.err.println("Input ended before all employee data was entered.");
                    return;
                }
            }

            // Calculate bonuses, adjusted salaries, and company-wide totals.
            double totalBonus = ZERO;
            double totalOldSalary = ZERO;
            double totalNewSalary = ZERO;
            for (int index = 0; index < salaries.length; index++) {
                double bonusRate = serviceYears[index] > BONUS_SERVICE_THRESHOLD
                        ? LONG_SERVICE_BONUS_RATE : STANDARD_BONUS_RATE;
                bonuses[index] = salaries[index] * bonusRate;
                newSalaries[index] = salaries[index] + bonuses[index];
                totalBonus += bonuses[index];
                totalOldSalary += salaries[index];
                totalNewSalary += newSalaries[index];
            }

            // Display each employee's salary details and the company totals.
            for (int index = 0; index < salaries.length; index++) {
                System.out.println("Employee " + (index + 1) + ": old salary = "
                        + salaries[index] + ", bonus = " + bonuses[index]
                        + ", new salary = " + newSalaries[index]);
            }
            System.out.println("Total bonus payout: " + totalBonus);
            System.out.println("Total old salary: " + totalOldSalary);
            System.out.println("Total new salary: " + totalNewSalary);
        }
    }

    private static double readNonNegativeValue(Scanner input, String prompt) {
        // Repeat the prompt until a finite non-negative value is entered.
        while (true) {
            System.out.print(prompt);
            if (!input.hasNext()) {
                return Double.NaN;
            }
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Enter a numeric value.");
                input.next();
                continue;
            }
            double value = input.nextDouble();
            if (!Double.isFinite(value) || value < ZERO) {
                System.err.println("Invalid value. Enter a finite non-negative value.");
                continue;
            }
            return value;
        }
    }
}
