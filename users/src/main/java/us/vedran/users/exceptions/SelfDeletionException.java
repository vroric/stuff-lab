package us.vedran.users.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import us.vedran.core.events.UserRole;

@Getter
public class SelfDeletionException extends RuntimeException {
    private final HttpStatus status = HttpStatus.FORBIDDEN;
    private final String userId;
    private final UserRole role;

    public SelfDeletionException(String userId, UserRole role) {
        super("You cannot delete yourself");
        this.userId = userId;
        this.role = role;
    }
}
