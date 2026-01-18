package com.employee.auth.annotation;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation to track method execution performance
 * Logs execution time and can trigger alerts for slow operations
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface TrackPerformance {

    /**
     * Threshold in milliseconds for slow operation warning
     * Default is 1000ms (1 second)
     */
    long threshold() default 1000;

    /***
     * whether to log to a separate performance log file
     */
    boolean separateLog() default false;

    /**
     * Custom metric name for this operation
     */
    String metricName() default "";

}
