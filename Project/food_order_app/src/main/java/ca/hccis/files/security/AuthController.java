package ca.hccis.files.security;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        // Demonstration credentials for this project
        if ("admin".equals(username)
                && "admin123".equals(password)) {
            String token = jwtService.generateToken(username);
            return ResponseEntity.ok(
                    Map.of("token", token)
            );
        }
        return ResponseEntity.status(401)
                .body(Map.of("error", "Invalid username or password"));
    }
}
