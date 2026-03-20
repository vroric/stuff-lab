package us.vedran.core.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class NotFoundException extends RuntimeException {
    private final HttpStatus code = HttpStatus.NOT_FOUND;
    private final String reason;

    public NotFoundException(String reason) {
        super(reason);
        this.reason = reason;
    }
}
