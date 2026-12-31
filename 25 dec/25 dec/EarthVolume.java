class EarthVolume {
    public static void main(String[] args) {
        double radiusKm = 6378.0;
        double kmToMilesFactor = 1.0 / 1.6; // 1 mile = 1.6 km

        double volumeKm3 = (4.0 / 3.0) * Math.PI * Math.pow(radiusKm, 3);
        double radiusMiles = radiusKm * kmToMilesFactor;
        double volumeMiles3 = (4.0 / 3.0) * Math.PI * Math.pow(radiusMiles, 3);

        System.out.println(
            "The volume of earth in cubic kilometers is " + volumeKm3 +
            " and cubic miles is " + volumeMiles3
        );
    }
}
