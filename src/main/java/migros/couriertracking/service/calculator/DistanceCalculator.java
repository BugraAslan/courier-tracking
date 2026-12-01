package migros.couriertracking.service;

public interface DistanceCalculator {

    double distanceOfMeters(double currentLatitude,
                            double currentLongitude,
                            double lastLatitude,
                            double lastLongitude);
}
