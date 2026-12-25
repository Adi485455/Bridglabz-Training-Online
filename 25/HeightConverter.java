import java.util.Scanner;

class HeightConverter {
    public static void main(String[] args) {
        double centimetersPerInch = 2.54;
        int inchesPerFoot = 12;
        Scanner input = new Scanner(System.in);
        double heightCentimeters = input.nextDouble();
        double totalInches = heightCentimeters / centimetersPerInch;
        int heightFeet = (int) (totalInches / inchesPerFoot);
        double remainingInches = totalInches - heightFeet * inchesPerFoot;

        System.out.println("Your Height in cm is " + heightCentimeters + " while in feet is "
                + heightFeet + " and inches is " + remainingInches);
        input.close();
    }
}
