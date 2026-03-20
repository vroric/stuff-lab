package us.vedran.auth.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import us.vedran.core.events.UserRole;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;

@Service
public class JwtService {

    private static final String ROLE = "role";
    private static final String ADMIN = "admin";
    private static final String USER = "user";

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration:900000}")  // 15 minutes default
    private long expiration;

    public String generateToken(String username, UserRole role) {
        return Jwts.builder()
                .subject(username)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSigningKey())
                .compact();
    }

    public boolean isValid(String token) {
        try {
            Claims claims = extractClaims(token);
            return validRole(claims);
        } catch (Exception e) {
            return false;   // tampered, expired, or malformed
        }
    }

    private boolean validRole(Claims claims) {
        return claims.containsKey(ROLE) &&
                ((String) claims.get(ROLE)).equalsIgnoreCase(ADMIN) ||
                ((String) claims.get(ROLE)).equalsIgnoreCase(USER);
    }

    public Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractUserId(String token) {
        return extractClaims(token).getSubject();
    }

    public String extractRole(String token) {
        return extractClaims(token).get("role", String.class);
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public UserDetails extractUserDetails(String token) {
        Claims claims = extractClaims(token);

        String userId = claims.getSubject();
        String role = (String) claims.get(ROLE);

        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()));
        return new User(userId, "", authorities);
    }
}