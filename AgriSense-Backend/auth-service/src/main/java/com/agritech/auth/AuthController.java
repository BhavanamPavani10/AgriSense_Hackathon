
package com.agritech.auth;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @PostMapping("/login")
    public Map<String, Object> login(
            @RequestBody Map<String, String> body) {

        String username = body.get("username");
        String password = body.get("password");

        if ("admin".equals(username)
                && "admin123".equals(password)) {

            return Map.of(
                "success", true,
                "token", "DEMO-AGRISENSE-TOKEN",
                "username", username,
                "role", "ADMIN"
            );
        }

        throw new ResponseStatusException(
            HttpStatus.UNAUTHORIZED,
            "Invalid credentials"
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
