package migros.couriertracking.listener;

import lombok.RequiredArgsConstructor;
import migros.couriertracking.model.event.CourierLocationEvent;
import migros.couriertracking.service.CourierLocationService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourierLocationConsumer {

    private final CourierLocationService courierLocationService;

    @KafkaListener(topics = "${kafka.topic.geolocation}",
            groupId = "${kafka.consumer.group-id}",
            containerFactory = "listenerContainerFactory")
    public void consumeLocationEvent(CourierLocationEvent event, Acknowledgment acknowledgment) {
        try {
            courierLocationService.processLocation(event);
            acknowledgment.acknowledge();
        } catch (Exception exception) {
            // TODO loglanacak sadece
        }

    }
}