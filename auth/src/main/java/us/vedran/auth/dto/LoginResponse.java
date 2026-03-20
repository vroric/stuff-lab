package us.vedran.auth.dto;

import lombok.Data;
import us.vedran.core.events.UserRole;

@Data
public class LoginResponse {
    String token;
    String userId;
    UserRole role;

    public LoginResponse(String token, String userId, UserRole role) {
        this.token = token;
        this.userId = userId;
        this.role = role;
    }
}
