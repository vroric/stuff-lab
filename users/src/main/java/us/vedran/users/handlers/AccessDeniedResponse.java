package us.vedran.users.handlers;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccessDeniedResponse {
    String userId;
    String role;
    String method;
    String resource;
}
