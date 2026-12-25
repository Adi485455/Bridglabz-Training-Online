class ProfitAndLoss {
    public static void main(String[] args) {
        double costPrice = 129;
        double sellingPrice = 191;
        double percentScale = 100;
        double profit = sellingPrice - costPrice;
        double profitPercentage = profit / costPrice * percentScale;
        String output = "The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice
                + "\n\nThe Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage;

        System.out.println(output);
    }
}
