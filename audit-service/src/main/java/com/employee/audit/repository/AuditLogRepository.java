package com.employee.audit.repository;

import com.employee.audit.model.AuditAction;
import com.employee.audit.model.AuditLog;
import com.employee.audit.model.AuditStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Audit Log Repository
 * MongoDB repository for audit log operations
 */
@Repository
public interface AuditLogRepository extends MongoRepository<AuditLog, String> {

    /**
     * Find audit logs by user ID
     */
    List<AuditLog> findByUserIdOrderByTimestampDesc(String userId, Pageable pageable);


    /**
     * Find audit logs by action type
     */
    List<AuditLog> findByActionOrderByTimestampDesc(AuditAction auditAction, Pageable pageable);


    /**
     * Find audit logs by status
     */
    List<AuditLog> findByStatusOrderByTimestampDesc(AuditStatus auditStatus, Pageable pageable);


    /**
     * Find audit logs within date ranges
     */
    List<AuditLog> findByTimestampBetweenOrderByTimestampDesc(LocalDateTime start, LocalDateTime end);


    /**
     * Find suspicious activity
     */
    List<AuditLog> findBySuspiciousTrueOrderByTimestampDesc();

    /**
     * Find sensitive activity
     */
    List<AuditLog> findBySensitiveTrueOrderByTimestampDesc(Pageable pageable);

    /**
     * Find by resource type and resource ID
     */
    List<AuditLog> findByResourceTypeAndResourceIdOrderByTimestampDesc(String resourceType, String resourceId);

    /**
     * Find by service name
     */
    List<AuditLog> findByServiceNameOrderByTimestampDesc(String serviceName, Pageable pageable);

    /**
     * Find by username
     */
    List<AuditLog> findByUsernameOrderByTimestampDesc(String userName, Pageable pageable);


    /**
     * Find by IP address
     */
    List<AuditLog> findByIpAddressOrderByTimestampDesc(String ipAddress, Pageable pageable);

    /**
     * Custom query : find by date range and action
     */
    @Query("{ 'timestamp' : { $gte : ?0, $lte : ?1 }, 'action' : ?2 }")
    List<AuditLog> findByDateRangeAndAction(LocalDateTime start, LocalDateTime end, AuditAction auditAction);


    /**
     * Custom query : find by failed operations
     */
    @Query("{ 'status' : 'FAILURE', 'timestamp' : { $gte : ?0 } }")
    List<AuditLog> findByFailedOperationsSince(LocalDateTime since);

    /**
     * Custom query : Count actions by user
     */
    @Query(value = "{ 'userId' : ?0, 'timestamp' : { $gte : ?1 } }", count = true)
    long countUserActionsSince(String userId, LocalDateTime since);


    /**
     * Custom query : find security events
     */
    @Query("{ 'action' : { $in ['UNAUTHORIZED_ACCESS', 'PERMISSION_DENIED', 'SUSPICIOUS_ACTIVITY', 'SQL_INJECTION_ATTEMPT', 'XSS_ATTEMPT']} }")
    List<AuditLog> findSecurityEvents(Pageable pageable);

}
