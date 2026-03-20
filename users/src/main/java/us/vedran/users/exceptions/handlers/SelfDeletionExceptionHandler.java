package us.vedran.users.exceptions.handlers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import us.vedran.users.exceptions.SelfDeletionException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class SelfDeletionExceptionHandler {
    @ExceptionHandler(SelfDeletionException.class)
    public ResponseEntity<Map<String, String>> handleSelfDeletionException(SelfDeletionException ex) {
        Map<String, String> body = new HashMap<>();
        body.put("error", ex.getMessage());
        body.put("userId", ex.getUserId());
        body.put("role", ex.getRole().name());
        return ResponseEntity.status(ex.getStatus()).body(body);
    }
}
