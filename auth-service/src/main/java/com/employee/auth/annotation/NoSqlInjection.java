package com.employee.auth.annotation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.hibernate.loader.NonUniqueDiscoveredSqlAliasException;

import java.lang.annotation.*;

/***
 * Custom validation annotation to prevent SQL Injection
 *
 * Usage:
 * @NoSqlInjection
 * private String username;
 *
 * This Annotation validation that the input does not contain
 * SQL injection pattern like:
 * - SQL keywords (SELECT, DROP etc)
 * - SQL operators (OR, AND, UNION)
 * - Comment sequence (--, /*,/ *)
 */
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = NoSqlInjectionValidator.class)
@Documented
public @interface NoSqlInjection {

    String message() default "Input contains potentailly malicious SQL content";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
