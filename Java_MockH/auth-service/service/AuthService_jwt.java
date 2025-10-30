package service;

import model.User;
import model.User;
import repository.UserRepository_jwt;
import security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService_jwt {
    private final UserRepository_jwt repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthService_jwt(UserRepository_jwt repo, PasswordEncoder encoder, JwtUtil jwtUtil) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    public String login(String username, String password) {
        User user = repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!encoder.matches(password, user.getPassword()))
            throw new RuntimeException("Invalid password");
        return jwtUtil.generateToken(user.getUsername(), user.getRole().toString());
    }

    public User register(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

	
}

