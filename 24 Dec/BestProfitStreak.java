public class BestProfitStreak {
    public static void main(String[] args) {
        int[] profits = {-2, 1, -3, 4, -1, 2, 1, -5};

        int currentStreak = profits[0];
        int bestStreak = profits[0];

        for (int i = 1; i < profits.length; i++) {
            currentStreak = Math.max(profits[i], currentStreak + profits[i]); // C++: max(...)
            bestStreak = Math.max(bestStreak, currentStreak);
        }

        System.out.println("Best Unbroken Streak Total: " + bestStreak);
    }
}