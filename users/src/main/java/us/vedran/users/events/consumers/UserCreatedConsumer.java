package us.vedran.users.events.consumers;

import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import us.vedran.core.events.Topics;
import us.vedran.core.events.UserEvent;
import us.vedran.core.events.UserEventType;
import us.vedran.users.jpa.UserRepository;
import us.vedran.users.mappers.UserEventMapper;

@Component
@AllArgsConstructor
public class UserCreatedConsumer {
    private static final Logger log = LoggerFactory.getLogger(UserCreatedConsumer.class);

    private final UserRepository userRepository;
    private final UserEventMapper mapper;

    @KafkaListener(
            topics = Topics.USER_CREATED,
            containerFactory = "listenerContainerFactory",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consume(UserEvent event) {
        if (event.getType().equals(UserEventType.CREATED)) {
            log.info("Processing 'user created' event for user <{}>", event.getUserId());
            mapper.map(event).ifPresent(userRepository::save);
        }
    }
}
