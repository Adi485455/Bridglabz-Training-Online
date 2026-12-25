import java.util.Scanner;

class MaximumHandshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long numberOfStudents = input.nextLong();
        if (numberOfStudents < 0) {
            throw new IllegalArgumentException("The number of students cannot be negative");
        }
        long firstFactor = numberOfStudents;
        long secondFactor = numberOfStudents - 1;
        if (firstFactor % 2 == 0) {
            firstFactor /= 2;
        } else {
            secondFactor /= 2;
        }
        long maximumHandshakes = Math.multiplyExact(firstFactor, secondFactor);

        System.out.println("The maximum number of handshakes is " + maximumHandshakes);
        input.close();
    }
}
