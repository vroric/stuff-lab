package us.vedran.users.utils;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import us.vedran.core.events.UserRole;

import java.util.Objects;

@Component
public class SecurityUtils {
    public String getUserId() {
        return (String) Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getPrincipal();
    }

    public UserRole getRole() {
        return Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication())
                .getAuthorities()
                .stream()
                .findFirst()
                .map(GrantedAuthority::getAuthority)
                .map(this::cleanRole)
                .map(UserRole::valueOf)
                .orElse(null);
    }

    private String cleanRole(String role) {
        return role.replace("ROLE_", "");
    }
}
