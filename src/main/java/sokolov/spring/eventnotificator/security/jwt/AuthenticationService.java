package sokolov.spring.eventnotificator.security.jwt;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;


@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenManager jwtTokenManager;

    public AuthenticationService(AuthenticationManager authenticationManager, JwtTokenManager jwtTokenManager) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenManager = jwtTokenManager;
    }

    public Long getCurrentUserId() {
        var scHolder = SecurityContextHolder.getContext();
        if (scHolder.getAuthentication() == null) {
            throw new IllegalArgumentException("user not authentication");
        }
        return Long.parseLong(String.valueOf(scHolder.getAuthentication().getCredentials()));
    }
}
