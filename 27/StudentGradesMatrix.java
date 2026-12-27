import java.util.Scanner;

public class StudentGradesMatrix {
    private static final int MINIMUM_STUDENT_COUNT = 1;
    private static final int ZERO = 0;
    private static final int SUBJECT_COUNT = 3;
    private static final double MINIMUM_MARK = 0.0;
    private static final double MAXIMUM_MARK = 100.0;
    private static final double TOTAL_MARKS_PER_SUBJECT = 100.0;
    private static final double SUBJECT_COUNT_AS_DOUBLE = 3.0;
    private static final double GRADE_A_LIMIT = 80.0;
    private static final double GRADE_B_LIMIT = 70.0;
    private static final double GRADE_C_LIMIT = 60.0;
    private static final double GRADE_D_LIMIT = 50.0;
    private static final double GRADE_E_LIMIT = 40.0;
    private static final String[] SUBJECT_NAMES = {"physics", "chemistry", "maths"};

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

            // Allocate the two-dimensional marks array and the result arrays.
            double[][] studentMarks = new double[studentCount][SUBJECT_COUNT];
            double[] percentages = new double[studentCount];
            String[] grades = new String[studentCount];

            // Read valid marks for every subject, retrying out-of-range entries.
            for (int studentIndex = ZERO; studentIndex < studentMarks.length; studentIndex++) {
                for (int subjectIndex = ZERO;
                        subjectIndex < studentMarks[studentIndex].length; subjectIndex++) {
                    studentMarks[studentIndex][subjectIndex] = readMark(input,
                            "Enter " + SUBJECT_NAMES[subjectIndex] + " mark for student "
                                    + (studentIndex + 1) + ": ");
                    if (Double.isNaN(studentMarks[studentIndex][subjectIndex])) {
                        System.err.println("Input ended before all student marks were entered.");
                        return;
                    }
                }
            }

            // Calculate each student's percentage and grade from the matrix.
            double maximumStudentMarks = TOTAL_MARKS_PER_SUBJECT * SUBJECT_COUNT_AS_DOUBLE;
            for (int studentIndex = ZERO; studentIndex < studentMarks.length; studentIndex++) {
                double totalMarks = ZERO;
                for (int subjectIndex = ZERO;
                        subjectIndex < studentMarks[studentIndex].length; subjectIndex++) {
                    totalMarks += studentMarks[studentIndex][subjectIndex];
                }
                percentages[studentIndex] = totalMarks / maximumStudentMarks
                        * TOTAL_MARKS_PER_SUBJECT;
                grades[studentIndex] = getGrade(percentages[studentIndex]);
            }

            // Display marks in each subject, percentage, and grade for every student.
            for (int studentIndex = ZERO; studentIndex < studentMarks.length; studentIndex++) {
                System.out.print("Student " + (studentIndex + 1) + ": ");
                for (int subjectIndex = ZERO;
                        subjectIndex < studentMarks[studentIndex].length; subjectIndex++) {
                    System.out.print(SUBJECT_NAMES[subjectIndex] + " = "
                            + studentMarks[studentIndex][subjectIndex] + ", ");
                }
                System.out.println("percentage = " + percentages[studentIndex]
                        + "%, grade = " + grades[studentIndex]);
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
