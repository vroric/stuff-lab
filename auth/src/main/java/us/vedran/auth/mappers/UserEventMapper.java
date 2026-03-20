package us.vedran.auth.mappers;

import org.springframework.stereotype.Component;
import us.vedran.auth.jpa.UserCredential;
import us.vedran.core.events.UserEvent;
import us.vedran.core.events.UserEventType;

import java.util.Map;
import java.util.Optional;

@Component
public class UserEventMapper {
    public Optional<UserEvent> map(UserCredential credential, UserEventType type, Map<String, String> data) {
        if (credential != null) {
            return Optional.of(UserEvent.builder()
                    .type(type)
                    .userId(credential.getId())
                    .role(credential.getRole())
                    .data(data)
                    .build());
        }
        return Optional.empty();
    }

    public Optional<UserEvent> map(String userId, UserEventType type) {
        return Optional.of(UserEvent.builder()
                .type(type)
                .userId(userId)
                .build());
    }
}
