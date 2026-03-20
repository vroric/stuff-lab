package us.vedran.users.services;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import us.vedran.core.events.Topics;
import us.vedran.core.events.UserEvent;
import us.vedran.core.events.UserEventType;
import us.vedran.core.events.UserRole;
import us.vedran.core.exceptions.NotFoundException;
import us.vedran.users.dto.User;
import us.vedran.users.events.producers.UserEventProducer;
import us.vedran.users.exceptions.SelfDeletionException;
import us.vedran.users.jpa.UserRepository;
import us.vedran.users.mappers.UserMapper;
import us.vedran.users.utils.SecurityUtils;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper mapper;
    private final UserEventProducer userEventProducer;
    private final SecurityUtils securityUtils;

    public Optional<User> getUser(String userId) {
        return Optional.of(userRepository.findById(userId)
                .map(mapper::map)
                .orElseThrow(() -> new NotFoundException("User id <%s> not found".formatted(userId))));
    }

    public Page<User> getUsers(Pageable pageable) {
        return userRepository.findAll(pageable).map(mapper::map);
    }

    @Transactional
    public void deleteUser(String userIdToDelete) {
        String requestingUserId = securityUtils.getUserId();
        if (userIdToDelete.equalsIgnoreCase(requestingUserId)) {
            UserRole role = securityUtils.getRole();
            throw new SelfDeletionException(userIdToDelete, role);
        }
        int deleted = userRepository.deleteByUserId(userIdToDelete);
        if (deleted < 1) {
            throw new NotFoundException("User with id <%s> does not exist".formatted(userIdToDelete));
        }
        userEventProducer.publish(Topics.USER_DELETED, UserEvent.builder()
                .type(UserEventType.DELETED)
                .userId(userIdToDelete)
                .build());
    }
}
