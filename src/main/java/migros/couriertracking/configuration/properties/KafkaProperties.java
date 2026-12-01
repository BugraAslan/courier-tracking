package nakitera.orderservice.configuration.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties("kafka")
public class KafkaProperties {

    private String boostrapServer;
    private Topic topic;

    @Getter
    @Setter
    public static class Topic {

        private String notification;
        private String groupId;
    }
}
