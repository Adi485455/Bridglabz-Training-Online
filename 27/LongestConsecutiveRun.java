import java.util.Arrays;

public class LongestConsecutiveRun {
    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};

        if (nums.length == 0) {
            System.out.println("Longest Consecutive Run Length: 0");
            return;
        }

        Arrays.sort(nums); // C++: sort(nums, nums + n);

        int longestStreak = 1;
        int currentStreak = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                continue; // Ignore duplicates
            } else if (nums[i] == nums[i - 1] + 1) {
                currentStreak++;
            } else {
                currentStreak = 1;
            }
            longestStreak = Math.max(longestStreak, currentStreak); // C++: max(...)
        }

        System.out.println("Longest Consecutive Run Length: " + longestStreak);
    }
}
