package com.employee.audit.dto;


import com.employee.audit.model.AuditAction;
import com.employee.audit.model.AuditStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditEvent implements Serializable {

    private static final long serialVersionID = 1L;

    //Who performed the action
    private String userId;
    private String username;
    private String userEmail;
    private Set<String> userRoles;

    //What the action performed
    private AuditAction action;
    private String resourceType;
    private String resourceId;
    private String description;

    //When and where
    private LocalDateTime timestamp;
    private String ipAddress;
    private String userAgent;
    private String sessionId;

    //Request details
    private String httpMethod;
    private String endpoint;
    private Map<String, Object> requestParams;

    //Response details
    private AuditStatus status;
    private Integer httpStatusCode;
    private String errorMessage;

    //additional metadata
    private Map<String, Object> metadata;
    private String serviceName;

    //data changes
    private Map<String, String> oldValue;
    private Map<String, String> newValue;

    //security flags
    private boolean sensitive;
    private boolean suspicious;
}
