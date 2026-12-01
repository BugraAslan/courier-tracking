package migros.couriertracking.producer;

import lombok.RequiredArgsConstructor;
import migros.couriertracking.configuration.properties.KafkaProperties;
import migros.couriertracking.model.event.CourierLocationEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CourierLocationProducer {

    private final KafkaTemplate<Long, CourierLocationEvent> kafkaTemplate;
    private final KafkaProperties kafkaProperties;

    @Async
    public void produceLocation(CourierLocationEvent event) {
        kafkaTemplate.send(kafkaProperties.getTopic().getGeolocation(), event.getCourierId(), event);
        // TODO loglanması gerek
    }
}
