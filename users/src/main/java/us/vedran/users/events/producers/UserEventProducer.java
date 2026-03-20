package us.vedran.users.events.producers;

import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import us.vedran.core.events.UserEvent;

@Component
@AllArgsConstructor
public class UserEventProducer {

    private static final Logger log = LoggerFactory.getLogger(UserEventProducer.class);

    private final KafkaTemplate<String, UserEvent> template;

    public void publish(String topic, UserEvent message) {
        log.info("Publishing to topic {}: {}", topic, message);
        template.send(topic, message)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to publish to topic {}: {}", topic, ex.getMessage());
                    } else {
                        log.info("Published to topic {} at offset {}", topic, result.getRecordMetadata().offset());
                    }
                });
    }
}
