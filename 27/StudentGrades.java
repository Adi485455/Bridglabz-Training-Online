import java.util.Scanner;

public class StudentGrades {
    private static final int MINIMUM_STUDENT_COUNT = 1;
    private static final int ZERO = 0;
    private static final int SUBJECT_COUNT = 3;
    private static final int PHYSICS_INDEX = 0;
    private static final int CHEMISTRY_INDEX = 1;
    private static final int MATHS_INDEX = 2;
    private static final double MINIMUM_MARK = 0.0;
    private static final double MAXIMUM_MARK = 100.0;
    private static final double TOTAL_MARKS_PER_SUBJECT = 100.0;
    private static final double SUBJECT_COUNT_AS_DOUBLE = 3.0;
    private static final double GRADE_A_LIMIT = 80.0;
    private static final double GRADE_B_LIMIT = 70.0;
    private static final double GRADE_C_LIMIT = 60.0;
    private static final double GRADE_D_LIMIT = 50.0;
    private static final double GRADE_E_LIMIT = 40.0;

    public static void main(String[] args) {
        // Create the input reader and request the number of students.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the number of students: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Enter an integer count.");
                return;
            }
            int studentCount = input.nextInt();
            if (studentCount < MINIMUM_STUDENT_COUNT) {
                System.err.println("Invalid count. Enter at least one student.");
                return;
            }

            // Allocate subject marks, percentage, and grade arrays.
            double[] physicsMarks = new double[studentCount];
            double[] chemistryMarks = new double[studentCount];
            double[] mathsMarks = new double[studentCount];
            double[] percentages = new double[studentCount];
            String[] grades = new String[studentCount];

            // Read marks in all three subjects, retrying out-of-range values.
            for (int studentIndex = ZERO; studentIndex < physicsMarks.length; studentIndex++) {
                physicsMarks[studentIndex] = readMark(input,
                        "Enter physics mark for student " + (studentIndex + 1) + ": ");
                if (Double.isNaN(physicsMarks[studentIndex])) {
                    System.err.println("Input ended before all student marks were entered.");
                    return;
                }
                chemistryMarks[studentIndex] = readMark(input,
                        "Enter chemistry mark for student " + (studentIndex + 1) + ": ");
                if (Double.isNaN(chemistryMarks[studentIndex])) {
                    System.err.println("Input ended before all student marks were entered.");
                    return;
                }
                mathsMarks[studentIndex] = readMark(input,
                        "Enter maths mark for student " + (studentIndex + 1) + ": ");
                if (Double.isNaN(mathsMarks[studentIndex])) {
                    System.err.println("Input ended before all student marks were entered.");
                    return;
                }
            }

            // Calculate each percentage and grade using the chart's grade boundaries.
            double maximumStudentMarks = TOTAL_MARKS_PER_SUBJECT * SUBJECT_COUNT_AS_DOUBLE;
            for (int studentIndex = ZERO; studentIndex < percentages.length; studentIndex++) {
                double totalMarks = physicsMarks[studentIndex]
                        + chemistryMarks[studentIndex] + mathsMarks[studentIndex];
                percentages[studentIndex] = totalMarks / maximumStudentMarks
                        * TOTAL_MARKS_PER_SUBJECT;
                grades[studentIndex] = getGrade(percentages[studentIndex]);
            }

            // Display subject marks, percentage, and grade for every student.
            for (int studentIndex = ZERO; studentIndex < percentages.length; studentIndex++) {
                System.out.println("Student " + (studentIndex + 1) + ": physics = "
                        + physicsMarks[studentIndex] + ", chemistry = "
                        + chemistryMarks[studentIndex] + ", maths = "
                        + mathsMarks[studentIndex] + ", percentage = "
                        + percentages[studentIndex] + "%, grade = " + grades[studentIndex]);
            }
        }
    }

    private static double readMark(Scanner input, String prompt) {
        // Repeat the prompt until a valid mark from zero through one hundred is entered.
        while (true) {
            System.out.print(prompt);
            if (!input.hasNext()) {
                return Double.NaN;
            }
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Enter a numeric mark.");
                input.next();
                continue;
            }
            double mark = input.nextDouble();
            if (!Double.isFinite(mark) || mark < MINIMUM_MARK || mark > MAXIMUM_MARK) {
                System.err.println("Invalid mark. Enter a value from 0 through 100.");
                continue;
            }
            return mark;
        }
    }

    private static String getGrade(double percentage) {
        // Return the letter grade corresponding to the percentage band in the chart.
        if (percentage >= GRADE_A_LIMIT) {
            return "A";
        }
        if (percentage >= GRADE_B_LIMIT) {
            return "B";
        }
        if (percentage >= GRADE_C_LIMIT) {
            return "C";
        }
        if (percentage >= GRADE_D_LIMIT) {
            return "D";
        }
        if (percentage >= GRADE_E_LIMIT) {
            return "E";
        }
        return "R";
    }
}
