package controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import model.User;
import service.AuthService_jwt;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService_jwt authService;
    public AuthController(AuthService_jwt authService) { this.authService = authService; }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        User created = authService.register(user);
        return ResponseEntity.ok(created);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User login) {
        String token = authService.login(login.getUsername(), login.getPassword());
        return ResponseEntity.ok(java.util.Map.of("token", token));
    }
}
