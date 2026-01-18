package com.employee.audit.service;

import com.employee.audit.dto.AuditEvent;
import com.employee.audit.model.AuditAction;
import com.employee.audit.model.AuditLog;
import com.employee.audit.model.AuditStatus;
import com.employee.audit.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Audit service
 * Handles audit log operations and storage n MongoDB
 */

@Service
@RequiredArgsConstructor
@Slf4j
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    /**
     * Save audit log from event
     */
    public AuditLog saveAuditLog(AuditEvent event) {

        log.debug("Saving audit log for action : {} by user: {}",
                event.getAction(),
                event.getUsername());

        AuditLog auditLog = AuditLog.builder()
                .userId(event.getUserId())
                .username(event.getUsername())
                .userEmail(event.getUserEmail())
                .userRoles(event.getUserRoles())
                .action(event.getAction())
                .resourceType(event.getResourceType())
                .resourceId(event.getResourceId())
                .description(event.getDescription())
                .timestamp(event.getTimestamp() != null ? event.getTimestamp() : LocalDateTime.now())
                .ipAddress(event.getIpAddress())
                .userAgent(event.getUserAgent())
                .sessionId(event.getSessionId())
                .httpMethod(event.getHttpMethod())
                .endpoint(event.getEndpoint())
                .requestParams(event.getRequestParams())
                .status(event.getStatus())
                .httpStatusCode(event.getHttpStatusCode())
                .errorMessage(event.getErrorMessage())
                .metadata(event.getMetadata())
                .serviceName(event.getServiceName())
                .oldValue(event.getOldValue())
                .newValue(event.getNewValue())
                .sensitive(event.isSensitive())
                .suspicious(event.isSuspicious())
                .expiresAt(LocalDateTime.now().plusDays(90))   //90 days rentention
                .build();

        AuditLog saved = auditLogRepository.save(auditLog);

        //Check for suspicious activity
        if(saved.isSuspicious()) {

            log.info("suspicious activity detected :{} by user : {} from IP:{}",
                    saved.getAction(), saved.getUsername(), saved.getIpAddress());

            //TODO Send Alert to security team
        }

        return saved;
    }


    /**
     * Find Audit log by user ID
     */
    public List<AuditLog> findByUserId(String userId, Pageable pageable) {
       return auditLogRepository.findByUserIdOrderByTimestampDesc(userId, pageable);
    }

    /**
     * Find Audit log by username
     */
    public List<AuditLog> findByUsername(String username, Pageable pageable) {
        return auditLogRepository.findByUsernameOrderByTimestampDesc(username, pageable);
    }


    /**
     * Find Audit log by action
     */
    public List<AuditLog> findByAction(AuditAction auditAction, Pageable pageable) {
        return auditLogRepository.findByActionOrderByTimestampDesc(auditAction, pageable);
    }

    /**
     * Find Audit log by status
     */
    public List<AuditLog> findByStatus(AuditStatus auditStatus, Pageable pageable) {
        return auditLogRepository.findByStatusOrderByTimestampDesc(auditStatus, pageable);
    }

    /**
     * Find Audit log by date rage
     */
    public List<AuditLog> findByDateRange(LocalDateTime start, LocalDateTime end) {
        return auditLogRepository.findByTimestampBetweenOrderByTimestampDesc(start, end);
    }


    /**
     * Find suspicious activity
     */
    public List<AuditLog> findSuspiciousActivity() {
        return auditLogRepository.findBySuspiciousTrueOrderByTimestampDesc();
    }


    /**
     * Find sensitive activity
     */
    public List<AuditLog> findSensitiveOperations(Pageable pageable) {
        return auditLogRepository.findBySensitiveTrueOrderByTimestampDesc(pageable);
    }

    /**
     * Find by resource
     */
    public List<AuditLog> findByResource(String resourceType, String resourceId) {
        return auditLogRepository.findByResourceTypeAndResourceIdOrderByTimestampDesc(resourceType, resourceId);
    }

    /**
     * Find by service name
     */
    public List<AuditLog> findByServiceName(String serviceName, Pageable pageable) {
        return auditLogRepository.findByServiceNameOrderByTimestampDesc(serviceName, pageable);
    }

    /**
     * Find by Ip address
     */
    public List<AuditLog> findByIpAddress(String ipAddress, Pageable pageable) {
        return auditLogRepository.findByIpAddressOrderByTimestampDesc(ipAddress, pageable);
    }

    /**
     * Find security events
     */
    public List<AuditLog> findSecurityEvents(Pageable pageable) {
        return auditLogRepository.findSecurityEvents(pageable);
    }

    /**
     * Find Failed operations
     */
    public List<AuditLog> findFailedOperations(LocalDateTime since) {
        return auditLogRepository.findByFailedOperationsSince(since);
    }

    /**
     * Get statistics
     */
    public Map<String, Object> getStatistics(int days) {

        LocalDateTime since = LocalDateTime.now().minusDays(days);

        Map<String, Object> stats = new HashMap<>();
        stats.put("period_days", days);
        stats.put("since", since);

        //count total logs
        long totalLogs = auditLogRepository.count();
        stats.put("total_logs", totalLogs);

        //Count suspicious activity
        long suspiciousCount = auditLogRepository.findBySuspiciousTrueOrderByTimestampDesc().size();
        stats.put("suspicious_activity", suspiciousCount);

        //Count failed operations
        long failedCount = auditLogRepository.findByFailedOperationsSince(since).size();
        stats.put("failed_operations", failedCount);

        //Count security events
        long securityEventsCount = auditLogRepository.findSecurityEvents(Pageable.unpaged()).size();
        stats.put("security_events", securityEventsCount);

        return stats;
    }

    /**
     * Count user actions since date
     */
    public long countUserActions(String userId, LocalDateTime since){
        return auditLogRepository.countUserActionsSince(userId, since);
    }
}
