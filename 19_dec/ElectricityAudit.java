public class ElectricityAudit {
    public static void main(String[] args) {
        int[] units = { 180, 220, 195, 310, 275, 200 };

        int sum = 0;
        int peakMonth = 1;
        int peakUnits = units[0];

        // First pass: calculate total and track peak 1-based month
        for (int i = 0; i < units.length; i++) {
            sum += units[i];
            if (units[i] > peakUnits) {
                peakUnits = units[i];
                peakMonth = i + 1;
            }
        }

        double average = (double) sum / units.length;

        // Second pass: count months strictly greater than average
        int aboveAvgCount = 0;
        for (int unit : units) {
            if (unit > average) {
                aboveAvgCount++;
            }
        }

        System.out.printf("6-Month Average : %.2f units%n", average);
        System.out.println("Peak Month : Month " + peakMonth + " (" + peakUnits + " units)");
        System.out.println("Above-Average Mos : " + aboveAvgCount);
    }
}
