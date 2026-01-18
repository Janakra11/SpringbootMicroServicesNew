package com.employee.auth.annotation;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Method-level annotation to trigger input validation via AOP
 *
 * Usage:
 * @ValidateInput
 * public User createUser(UserRequest request){
 *     //Method implementation
 * }
 *
 * This annotation triggers SecurityValidationAspect which validates
 * all String parameters for SQL injection and XSS attacks before
 * this methods executes.
 */

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidateInput {

    /**
     * Whether to throw exception on validation failure
     * Default : true
     */
    boolean throwOnFailure() default true;

    /**
     * whether to log validation attempts
     * Default : true
     */
    boolean logAttempts() default true;
}
