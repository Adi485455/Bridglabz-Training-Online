import java.util.Scanner;

public class StudentVotingEligibility {
    private static final int STUDENT_COUNT = 10;
    private static final int MINIMUM_VOTING_AGE = 18;
    private static final int ZERO = 0;

    public static void main(String[] args) {
        // Create the input reader and allocate storage for student ages.
        try (Scanner input = new Scanner(System.in)) {
            int[] studentAges = new int[STUDENT_COUNT];

            // Read one age for each student, stopping if an entry is not an integer.
            for (int index = 0; index < studentAges.length; index++) {
                System.out.print("Enter the age of student " + (index + 1) + ": ");
                if (!input.hasNextInt()) {
                    System.err.println("Invalid input. Enter an integer age.");
                    return;
                }
                studentAges[index] = input.nextInt();
            }

            // Report invalid ages and voting eligibility for every student.
            for (int index = 0; index < studentAges.length; index++) {
                int age = studentAges[index];
                if (age < ZERO) {
                    System.out.println("Invalid age: " + age);
                } else if (age >= MINIMUM_VOTING_AGE) {
                    System.out.println("The student with age " + age + " can vote.");
                } else {
                    System.out.println("The student with age " + age + " cannot vote.");
                }
            }
        }
    }
}
