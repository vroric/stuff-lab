package us.vedran.users.mappers;

import org.springframework.stereotype.Component;
import us.vedran.users.dto.User;

@Component
public class UserMapper {
    public User map(us.vedran.users.jpa.User user) {
        return User.builder()
                .id(user.getId())
                .name(user.getName())
                .role(user.getRole())
                .build();
    }
}
