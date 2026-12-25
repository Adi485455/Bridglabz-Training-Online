class CourseFeeDiscount {
    public static void main(String[] args) {
        double fee = 125000;
        double discountPercent = 10;
        double percentScale = 100;
        double discount = fee * discountPercent / percentScale;
        double discountedFee = fee - discount;

        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + discountedFee);
    }
}
