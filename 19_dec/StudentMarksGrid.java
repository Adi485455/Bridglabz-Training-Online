public class StudentMarksGrid {
    public static void main(String[] args) {
        int[][] marks = {
                {80, 70, 90},
                {60, 80, 70},
                {100, 90, 80}
        };

        int rows = marks.length;
        int cols = marks[0].length;

        double[] studentSum = new double[rows];
        double[] subjectSum = new double[cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                studentSum[i] += marks[i][j];
                subjectSum[j] += marks[i][j];
            }
        }

        for (int i = 0; i < rows; i++) {
            if (i > 0) System.out.print(" | ");
            System.out.printf("Student %d Avg: %.2f", i + 1, studentSum[i] / cols);
        }
        System.out.println();

        for (int j = 0; j < cols; j++) {
            if (j > 0) System.out.print(" | ");
            System.out.printf("Subject %d Avg: %.2f", j + 1, subjectSum[j] / rows);
        }
        System.out.println();
    }
}
