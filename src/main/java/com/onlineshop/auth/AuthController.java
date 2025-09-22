package com.onlineshop.auth;

import com.onlineshop.auth.dto.SignupRequest;
import com.onlineshop.user.Role;
import com.onlineshop.user.User;
import com.onlineshop.user.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;

    public AuthController(UserRepository userRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    @PostMapping("/signup")
    public User signup(@Valid @RequestBody SignupRequest req) {
        if (userRepo.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email already used");
        }
        User user = User.builder()
            .email(req.getEmail())
            .password(encoder.encode(req.getPassword())) // store encoded password
            .role(Role.CUSTOMER)
            .name(req.getName())
            .address(req.getAddress())
            .city(req.getCity())
            .build();

        return userRepo.save(user); // directly return saved user
    }
}
