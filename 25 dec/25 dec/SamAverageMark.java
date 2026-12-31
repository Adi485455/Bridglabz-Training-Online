class SamAverageMark {
    public static void main(String[] args) {
        String name = "Sam";
        int mathsMark = 94;
        int physicsMark = 95;
        int chemistryMark = 96;
        int totalSubjects = 3;

        double averageMark = (mathsMark + physicsMark + chemistryMark) / (double) totalSubjects;

        System.out.println(name + "'s average mark in PCM is " + averageMark);
    }
}
