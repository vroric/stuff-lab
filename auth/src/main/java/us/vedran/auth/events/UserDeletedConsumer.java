package us.vedran.auth.events;

import lombok.AllArgsConstructor;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.stereotype.Component;
import us.vedran.auth.jpa.CredentialsRepository;
import us.vedran.core.events.Topics;
import us.vedran.core.events.UserEvent;
import us.vedran.core.events.UserEventType;

import java.util.HashMap;
import java.util.Map;

@Component
@AllArgsConstructor
public class UserDeletedConsumer {
    private static final Logger log = LoggerFactory.getLogger(UserDeletedConsumer.class);

    private final CredentialsRepository credentialsRepository;

    @KafkaListener(
            topics = Topics.USER_DELETED,
            containerFactory = "listenerContainerFactory",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consume(UserEvent event) {
        if (event.getType().equals(UserEventType.DELETED)) {
            log.info("Processing 'user deleted' event for user <{}>", event.getUserId());
            credentialsRepository.deleteById(event.getUserId());
        }
    }
}
