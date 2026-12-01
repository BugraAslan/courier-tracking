package migros.couriertracking.service;

import migros.couriertracking.service.calculator.HaversineDistanceCalculator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class HaversineDistanceCalculatorTest {

    @InjectMocks
    private HaversineDistanceCalculator haversineDistanceCalculator;

    @Test
    void shouldCalculateDistanceBetweenIstanbulAndAnkara() {
        double distance = haversineDistanceCalculator.distanceOfMeters(41.0082, 28.9784,
                                                                       39.9334, 32.8597);
        assertEquals(349356, distance, 1);
    }

    @Test
    void shouldCalculateDistanceBetweenTwoPointsOnEquator() {
        double distance = haversineDistanceCalculator.distanceOfMeters(0.0, 0.0,
                                                                       0.0, 1.0);
        assertEquals(111195, distance, 1);
    }

    @Test
    void shouldReturnZeroForSameCoordinates() {
        double distance = haversineDistanceCalculator.distanceOfMeters(41.0082, 28.9784,
                                                                       41.0082, 28.9784);
        assertEquals(0.0, distance, 0);
    }
}
