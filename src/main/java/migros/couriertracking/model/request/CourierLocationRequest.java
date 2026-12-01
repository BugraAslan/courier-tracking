package migros.couriertracking.model.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourierGeolocationRequest {

    @NotNull(message = "Courier id can't be null!")
    private Long courierId;

    @NotNull(message = "Times can't be null!")
    private Instant time;

    @NotNull(message = "Latitude can't be null!")
    @DecimalMin("-90.0")
    @DecimalMax("90.0")
    private Double latitude;

    @NotNull(message = "Longitude can't be null!")
    @DecimalMin("-180.0")
    @DecimalMax("180.0")
    private Double longitude;
}
