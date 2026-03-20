package us.vedran.users.mappers;

import org.springframework.stereotype.Component;
import us.vedran.core.events.Constants;
import us.vedran.core.events.UserEvent;
import us.vedran.users.jpa.User;

import java.util.Optional;

@Component
public class UserEventMapper {
    public Optional<User> map(UserEvent event) {
        return Optional.of(User.builder()
                .id(event.getUserId())
                .name(event.getData().get(Constants.USER_DISPLAY_NAME))
                .role(event.getRole())
                .build());
    }
}
