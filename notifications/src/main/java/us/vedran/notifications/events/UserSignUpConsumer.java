package us.vedran.notifications.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import us.vedran.core.events.UserEvent;
import us.vedran.notifications.services.NotificationService;

@Component
public class UserSignUpConsumer {

    private static final Logger log = LoggerFactory.getLogger(UserSignUpConsumer.class);

    private final NotificationService notificationService;

    public UserSignUpConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(
            topics = "user.signup",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consume(UserEvent event) {
        notificationService.handle(event);
    }
}