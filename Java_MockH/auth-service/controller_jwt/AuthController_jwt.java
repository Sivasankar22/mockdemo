package controller_jwt;



import model.User;
import service.AuthService_jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController_jwt {
    private final AuthService_jwt authService;

    public AuthController_jwt(AuthService_jwt authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return authService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
       
    	return authService.login(user.getUsername(), user.getPassword());
    }
}
