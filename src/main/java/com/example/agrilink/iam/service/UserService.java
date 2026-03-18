package com.example.agrilink.iam.service;


import com.example.agrilink.iam.Repository.UserRepository;
import com.example.agrilink.iam.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final AuditLogService auditLogService;

    public UserService(UserRepository repo,
                       PasswordEncoder encoder,
                       AuditLogService auditLogService) {
        this.repo = repo;
        this.encoder = encoder;
        this.auditLogService = auditLogService;
    }

    public User register(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        User saved = repo.save(user);
        auditLogService.log("REGISTER", user.getUsername());
        return saved;
    }

    public User updateUser(User user) {
        User updated = repo.save(user);
        auditLogService.log("UPDATE_USER", user.getUsername());
        return updated;
    }

    public void deleteUser(Long id) {
        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        repo.delete(user);
        auditLogService.log("DELETE_USER", user.getUsername());
    }
}

