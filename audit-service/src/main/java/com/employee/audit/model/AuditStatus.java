package com.employee.audit.model;
/**
 *Audit status Enum
 * Represents the outcome of an audited operations
 */
public enum AuditStatus {

    //operation completed successfully
    SUCCESS,

    //operation Failed
    FAILURE,

    //Operation partially completed
    PARTIAL,

    //Operation is pending
    PENDING,

    //Operation is blocked for security reason
    BLOCKED
}
