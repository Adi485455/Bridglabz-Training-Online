import java.util.Scanner;

public class IncomeTaxCalculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Annual Taxable Income: Rs ");
        double income=sc.nextDouble();

        double baseTax = 0.0;

        if (income > 1200000){
            baseTax+=(income - 1200000) * 0.15;
            baseTax+= (1200000 - 700000) * 0.10;
            baseTax+=(700000- 300000) * 0.05;
        } else if (income > 700000) {
            baseTax+=(income-700000) * 0.10;
            baseTax+=(700000-300000) * 0.05;
        }else if (income > 300000) {
            baseTax+=(income-300000) * 0.05;
        }

        double cess = baseTax * 0.04;
        double TotalTax = baseTax + cess;
        double netTakeHome = income-TotalTax;


        System.out.printf("Base Tax     : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%)    : Rs %.2f%n", cess);
        System.out.printf("Total Tax    : Rs %.2f%n", TotalTax);
        System.out.printf("Net Take-Home : Rs %.2f%n", netTakeHome);


    }
}