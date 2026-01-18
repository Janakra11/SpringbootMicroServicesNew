package com.employee.auth.annotation;

import io.netty.handler.logging.LogLevel;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation to mark methods for detailed logging
 * Logs method entry, exit, parameters, return values and execution time
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Loggable {

    /**
     * Log level for this method
     */
    LogLevel value() default LogLevel.INFO;

    /**
     * Whether to log method parameters
     */
    boolean logParams() default true;

    /**
     * Whether to log return values
     */
    boolean logResult() default true;

    /**
     * whether to log execution time
     */
    boolean logExecutionTime() default true;

    enum logLevel{
        TRACE, DEBUG, INFO, WARN, ERROR
    }
}
