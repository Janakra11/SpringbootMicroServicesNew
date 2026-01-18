package com.employee.audit.controller;

import com.employee.audit.model.AuditLog;
import com.employee.audit.service.AuditService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Audit Controller
 * REST API for querying audit logs
 */

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
@Slf4j
public class AuditController {

    private final AuditService auditService;

    /**
     * Get audit logs by user ID
     */
    @GetMapping(value="/user/{userId}")
    public ResponseEntity<List<AuditLog>> getUserAuditLogs(
            @PathVariable String userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size) {

        log.info("Fetching audit logs for user :{}", userId);
        Pageable pageable = PageRequest.of(page, size);
        List<AuditLog> logs = auditService.findByUser(userId, pageable);

        return ResponseEntity.ok(logs);
    }

    /**
     *
     *
     */
}
