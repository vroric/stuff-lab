package us.vedran.notifications.services;

import org.springframework.stereotype.Service;
import us.vedran.core.events.UserEvent;

@Service
public class NotificationService {
    public void handle(UserEvent event) {
    }
}
