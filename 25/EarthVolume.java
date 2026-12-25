class EarthVolume {
    public static void main(String[] args) {
        double earthRadiusKilometers = 6378;
        double kilometersPerMile = 1.6;
        double earthRadiusMiles = earthRadiusKilometers / kilometersPerMile;
        double sphereVolumeNumerator = 4.0;
        double sphereVolumeDenominator = 3.0;
        double sphereVolumeFactor = sphereVolumeNumerator / sphereVolumeDenominator;
        double volumeCubicKilometers = sphereVolumeFactor * Math.PI
                * earthRadiusKilometers * earthRadiusKilometers * earthRadiusKilometers;
        double volumeCubicMiles = sphereVolumeFactor * Math.PI
                * earthRadiusMiles * earthRadiusMiles * earthRadiusMiles;

        System.out.println("The volume of earth in cubic kilometers is " + volumeCubicKilometers
                + " and cubic miles is " + volumeCubicMiles);
    }
}
