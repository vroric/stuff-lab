package us.vedran.auth.services;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import us.vedran.auth.dto.LoginRequest;
import us.vedran.auth.dto.LoginResponse;
import us.vedran.auth.dto.SignUpRequest;
import us.vedran.auth.events.UserEventProducer;
import us.vedran.auth.jpa.CredentialsRepository;
import us.vedran.auth.jpa.UserCredential;
import us.vedran.auth.mappers.UserEventMapper;
import us.vedran.core.events.Topics;
import us.vedran.core.events.UserEventType;

import java.util.Map;

import static us.vedran.core.events.Constants.USER_DISPLAY_NAME;

@Service
@AllArgsConstructor
public class AuthService {
    private final CredentialsRepository credentialsRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserEventProducer userEventProducer;
    private final UserEventMapper userEventMapper;

    public LoginResponse signUp(SignUpRequest request) {
        if (credentialsRepository.findById(request.getUserId()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User id already taken");
        }
        UserCredential credential = new UserCredential();
        credential.setId(request.getUserId());
        credential.setPassword(passwordEncoder.encode(request.getPassword()));  // bcrypt hash
        credential.setRole(request.getRole());
        credentialsRepository.save(credential);
        String token = jwtService.generateToken(credential.getId(), credential.getRole());
        publishUserCreatedEvent(request, credential);
        return new LoginResponse(token, credential.getId(), credential.getRole());
    }

    public LoginResponse login(LoginRequest request) {
        UserCredential credential = credentialsRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), credential.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }
        String token = jwtService.generateToken(credential.getId(), credential.getRole());
        return new LoginResponse(token, credential.getId(), credential.getRole());
    }

    private void publishUserCreatedEvent(SignUpRequest request, UserCredential credential) {
        Map<String, String> data = Map.of(USER_DISPLAY_NAME, request.getDisplayName());
        userEventMapper.map(credential, UserEventType.CREATED, data)
                .ifPresent(event -> userEventProducer.publish(Topics.USER_CREATED, event));
    }
}
