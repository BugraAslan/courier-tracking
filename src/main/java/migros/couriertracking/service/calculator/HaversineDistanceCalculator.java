package migros.couriertracking.service;

import migros.couriertracking.service.calculator.DistanceCalculator;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class HaversineDistanceCalculator implements DistanceCalculator {

    public double distanceOfMeters(double currentLatitude,
                                   double currentLongitude,
                                   double lastLatitude,
                                   double lastLongitude) {
        return 0;
    }
}
