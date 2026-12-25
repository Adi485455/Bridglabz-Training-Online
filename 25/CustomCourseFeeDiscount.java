import java.util.Scanner;

class CustomCourseFeeDiscount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double fee = input.nextDouble();
        double discountPercent = input.nextDouble();
        double percentScale = 100;
        double discount = fee * discountPercent / percentScale;
        double discountedFee = fee - discount;

        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + discountedFee);
        input.close();
    }
}
