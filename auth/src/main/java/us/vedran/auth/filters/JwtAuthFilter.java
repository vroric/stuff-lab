package us.vedran.auth.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.util.Strings;
import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.filter.OncePerRequestFilter;
import us.vedran.auth.services.JwtService;

import java.io.IOException;

@Deprecated
public class JwtAuthFilter extends OncePerRequestFilter {
    private final static String AUTHORIZATION_HEADER = "Authorization";
    private final static String BEARER = "Bearer ";

    private final JwtService jwtService;

    public JwtAuthFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader(AUTHORIZATION_HEADER);
        if (!Strings.isEmpty(authHeader) && authHeader.startsWith(BEARER)) {
            String token = authHeader.substring(7); // strip "Bearer " part

            if (jwtService.isValid(token)) {
                // extract user details from the token
                UserDetails userDetails = jwtService.extractUserDetails(token);
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                // optional but recommended: attach request details to the authentication
                // auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // set auth in context
                SecurityContextHolder.getContext().setAuthentication(auth);
            } else {
                // reject immediately if token is present but invalid
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}
