class KmToMilesFixed {
    public static void main(String[] args) {
        double kilometers = 10.8;
        // Using the conversion factor from the problem hint: 1 km = 1.6 miles
        double kmToMilesFactor = 1.6;

        double miles = kilometers * kmToMilesFactor;

        System.out.println("The distance " + kilometers + " km in miles is " + miles);
    }
}
