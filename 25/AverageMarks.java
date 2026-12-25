class AverageMarks {
    public static void main(String[] args) {
        String studentName = "Sam";
        double mathsMarks = 94;
        double physicsMarks = 95;
        double chemistryMarks = 96;
        int numberOfSubjects = 3;
        double averageMarks = (mathsMarks + physicsMarks + chemistryMarks) / numberOfSubjects;

        System.out.println(studentName + "'s average mark in PCM is " + averageMarks);
    }
}
