package us.vedran.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import us.vedran.core.events.UserRole;

@Data
public class SignUpRequest {
    @NotBlank
    @Size(min = 3, max = 50, message = "User id must be between 3 and 50 characters")
    private String userId;

    @NotBlank
    @Size(min = 1, max = 50, message = "Display name must be between 1 and 50 characters")
    private String displayName;

    @NotBlank
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;

    @NotNull
    private UserRole role;
}
