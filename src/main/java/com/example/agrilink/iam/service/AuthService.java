package com.example.agrilink.iam.service;


import com.example.agrilink.iam.Repository.UserRepository;
import com.example.agrilink.iam.entity.User;
import com.example.agrilink.iam.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository repo;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder encoder;
    private final AuditLogService auditLogService;

    public AuthService(UserRepository repo,
                       JwtUtil jwtUtil,
                       PasswordEncoder encoder,
                       AuditLogService auditLogService) {
        this.repo = repo;
        this.jwtUtil = jwtUtil;
        this.encoder = encoder;
        this.auditLogService = auditLogService;
    }

    public String login(String username, String password) {
        User user = repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(username);
        auditLogService.log("LOGIN", username);
        return token;
    }
}
