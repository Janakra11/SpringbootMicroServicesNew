package com.employee.auth.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation to mark methods for security audit logging
 * Tracks who performed what action and when
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface AuditLog {

    /**
     * Action being performed (eg., "USER_LOGIN", "USER_REGISTRATION")
     */
    String action();

    /***
     * Resource type being accessed (eg.,"USER", "EMPLOYEE", "DEPARTMENT")
     */
    String resourceType() default "";

    /**
     * Whether this is a sensitive operation requiring extra logging
     */
    boolean sensitive() default false;

    /**
     * Description of the operation
     */
    String description() default "";
}
