package com.employee.auth.annotation;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation for role-based access control
 * Validation that the current user has the required role(s)
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface RequiresRole {

    /**
     * Required roles (user must have at least one)
     */
    String[] value();

    /**
     * Whether all roles are required (AND logic) OR just one (OR logic)
     * Default is false (OR logic - user needs at least one role)
     */
    boolean requireAll() default false;

    /**
     * Custom error message when access is denied
     */
    String message() default "Access denied: insufficient permission";
}
