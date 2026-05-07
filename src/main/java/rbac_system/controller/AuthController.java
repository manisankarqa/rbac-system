package rbac_system.controller;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import rbac_system.config.JwtUtil;
import rbac_system.dto.AuthRequest;
import rbac_system.entity.User;
import rbac_system.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest authRequest) {

        User user = userRepository.findByUsername(authRequest.getUsername());

        if (user != null &&
                passwordEncoder.matches(
                        authRequest.getPassword(),
                        user.getPassword())) {

            return jwtUtil.generateToken(user.getUsername());
        }

        return "Invalid Username or Password";
    }
}