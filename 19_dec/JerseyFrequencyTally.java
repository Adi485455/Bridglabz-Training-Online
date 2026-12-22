import java.util.LinkedHashMap;
import java.util.Map;

public class JerseyFrequencyTally {
    public static void main(String[] args) {
        int[] tags = {3, 1, 3, 2, 1, 3, 4};

        // LinkedHashMap preserves arrival order while avoiding duplicates
        Map<Integer, Integer> counts = new LinkedHashMap<>();

        for (int tag : tags) {
            counts.put(tag, counts.getOrDefault(tag, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue() + " player(s)");
        }
    }
}
