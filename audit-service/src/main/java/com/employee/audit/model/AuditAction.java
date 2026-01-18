package com.employee.audit.model;

/***
 * Audit Action Enum
 * Defines all possible actions that can be audited in the system
 */
public enum AuditAction {

    //Authentication action
    USER_LOGIN,
    USER_LOGOUT,
    USER_REGISTRATION,
    PASSWORD_CHANGE,
    PASSWORD_PRESET,
    TOKEN_REFRESH,
    SESSION_EXPIRED,

    //User Management Actions
    USER_CREATE,
    USER_UPDATE,
    USER_DELETE,
    USER_VIEW,
    USER_LIST,

    //Employee Operations
    EMPLOYEE_CREATE,
    EMPLOYEE_UPDATE,
    EMPLOYEE_DELETE,
    EMPLOYEE_VIEW,
    EMPLOYEE_LIST,

    //Department Operations
    DEPARTMENT_CREATE,
    DEPARTMENT_UPDATE,
    DEPARTMENT_DELETE,
    DEPARTMENT_VIEW,
    DEPARTMENT_LIST,

    //Security events
    UNAUTHORIZED_ACCESS,
    PERMISSION_DENIED,
    SUSPICIOUS_ACTIVITY,
    SQL_INJECTION_ATTEMPT,
    XSS_ATTEMPT,
    LOG_FORGING_ATTEMPT,
    INVALID_TOKEN,
    EXPIRED_TOKEN,

    //System Events
    API_KEY_GENERATED,
    CONFIG_CHANGE,
    SYSTEM_ERROR
}
