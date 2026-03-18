package com.example.agrilink.iam.contoller;


import com.example.agrilink.iam.Repository.AuditLogRepository;
import com.example.agrilink.iam.entity.AuditLog;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/audit")
public class AuditLogController {
    private final AuditLogRepository repo;

    public AuditLogController(AuditLogRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/logs")
    public List<AuditLog> getAllLogs() {
        return repo.findAll();
    }
}

