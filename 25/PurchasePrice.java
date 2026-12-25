import java.util.Scanner;

class PurchasePrice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double unitPrice = input.nextDouble();
        int quantity = input.nextInt();
        double totalPurchasePrice = unitPrice * quantity;

        System.out.println("The total purchase price is INR " + totalPurchasePrice
                + " if the quantity is " + quantity + " and unit price is INR " + unitPrice);
        input.close();
    }
}
