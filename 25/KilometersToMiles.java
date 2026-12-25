class KilometersToMiles {
    public static void main(String[] args) {
        double kilometers = 10.8;
        double milesPerKilometer = 1.0 / 1.6;
        double miles = kilometers * milesPerKilometer;

        System.out.println("The distance " + kilometers + " km in miles is " + miles);
    }
}
