import java.util.ArrayList;

public class SortedOverlapDeduplicator {
    public static void main(String[] args) {
        int[] shelfA = {10, 20, 20, 30, 50};
        int[] shelfB = {20, 30, 30, 40, 50};

        int i = 0, j = 0;
        ArrayList<Integer> shared = new ArrayList<>(); // C++: vector<int> shared;

        while (i < shelfA.length && j < shelfB.length) {
            if (shelfA[i] < shelfB[j]) {
                i++;
            } else if (shelfA[i] > shelfB[j]) {
                j++;
            } else {
                // Add only if not already the last element recorded
                if (shared.isEmpty() || shared.get(shared.size() - 1) != shelfA[i]) {
                    shared.add(shelfA[i]);
                }
                i++;
                j++;
            }
        }

        System.out.println("Unique Shared Codes: " + shared);
    }
}