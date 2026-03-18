package com.example.agrilink.iam.service;


import com.example.agrilink.iam.Repository.AuditLogRepository;
import com.example.agrilink.iam.entity.AuditLog;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditLogService {
    private final AuditLogRepository repository;

    public AuditLogService(AuditLogRepository repository) {
        this.repository = repository;
    }

    public void log(String action, String performedBy) {
        AuditLog log = AuditLog.builder()
                .action(action)
                .performedBy(performedBy)
                .timestamp(LocalDateTime.now())
                .build();

        repository.save(log);
    }
}
