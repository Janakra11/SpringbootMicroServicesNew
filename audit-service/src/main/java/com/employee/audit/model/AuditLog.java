package com.employee.audit.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;

/**
 * Audit log MongoDB Document
 * Stores comprehensive audit trail for all user operation
 */
@Document(collection = "audit_log")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog {

    @Id
    private String id;//MongoDB ObjectId

    //Who performed the action
    @Indexed
    private String userId;
    private String username;
    private String userEmail;
    private Set<String> userRoles;

    //What action was performed
    @Indexed
    private AuditAction action;
    private String resourceType; //USER, EMPLOYEE, DEPARTMENT
    private String resourceId;
    private String description;

    //When and where
    @Indexed
    private LocalDateTime timestamp;
    private String ipAddress;
    private String userAgent;
    private String sessionId;

    //Request details
    private String httpMethod; //GET, POST, PUT, DELETE
    private String endpoint;
    private Map<String, Object> requestParams;

    //Response details
    @Indexed
    private AuditStatus status;
    private Integer httpStatusCode;
    private String errorMessage;

    //additional metadata
    private Map<String, Object> metadata;
    @Indexed
    private String serviceName; //auth-service , employee-service

    //data changes (for update operation)
    private Map<String, String> oldValue;
    private Map<String, String> newValue;

    //security flags
    private boolean sensitive;
    @Indexed
    private boolean suspicious;

    //TTL-Documentation expire after 90 days
    @Indexed(expireAfter = "7776000")// 90 days in seconds
    private LocalDateTime expiresAt;
}
