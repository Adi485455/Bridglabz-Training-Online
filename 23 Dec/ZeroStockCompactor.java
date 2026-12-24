import java.util.Arrays;

public class ZeroStockCompactor {
    public static void main(String[] args) {
        int[] row = {0, 14, 0, 28, 9, 0, 35};
        int writePos = 0;

        // Move non-zero counts forward in original order
        for (int i = 0; i < row.length; i++) {
            if (row[i] != 0) {
                row[writePos] = row[i];
                writePos++;
            }
        }

        // Fill trailing slots with 0
        while (writePos < row.length) {
            row[writePos] = 0;
            writePos++;
        }

        System.out.println("Compacted Row: " + Arrays.toString(row));
    }
}