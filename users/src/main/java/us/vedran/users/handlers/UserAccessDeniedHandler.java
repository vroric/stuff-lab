package us.vedran.users.handlers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@Component
@AllArgsConstructor
public class UserAccessDeniedHandler implements AccessDeniedHandler {
    private final String UNKNOWN = "unknown";
    private final ObjectMapper mapper;

    @Override
    public void handle(@NonNull HttpServletRequest request, HttpServletResponse response, @NonNull AccessDeniedException ex) throws IOException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String userId = getUserId(auth);
        String role = getRole(auth);
        String accessDeniedResponse = accessDeniedResponse(request, userId, role);

        response.setStatus(HttpStatus.FORBIDDEN.value());
        response.setContentType("application/json");
        response.getWriter().write(accessDeniedResponse);
    }

    private String getUserId(Authentication auth) {
        return auth != null ? auth.getName() : UNKNOWN;
    }

    private String getRole(Authentication auth) {
        String role = UNKNOWN;
        if (auth != null) {
            role = auth.getAuthorities()
                    .stream()
                    .findFirst()
                    .map(GrantedAuthority::getAuthority)
                    .map(this::cleanRole)
                    .orElse(UNKNOWN);
        }
        return role;
    }

    private String accessDeniedResponse(HttpServletRequest request, String userId, String role) {
        AccessDeniedResponse response = AccessDeniedResponse.builder()
                .userId(userId)
                .role(role)
                .method(request.getMethod())
                .resource(request.getRequestURI())
                .build();
        return mapper.writeValueAsString(response);
    }

    private String cleanRole(String role) {
        return role.replace("ROLE_", "");
    }
}
