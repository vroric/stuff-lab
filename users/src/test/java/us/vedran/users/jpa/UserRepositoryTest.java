package us.vedran.users.jpa;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import us.vedran.core.events.UserRole;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    UserRepository repository;

    @Test
    void deleteByUserId() {
        User user = new User(UUID.randomUUID().toString(), UserRole.ADMIN, "user1");
        User saved = repository.save(user);
        assertNotNull(saved);
        int deleted = repository.deleteByUserId(saved.getId());
        assertEquals(1, deleted);
    }
}