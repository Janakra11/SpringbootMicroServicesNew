package com.employee.auth.annotation;

import org.springframework.transaction.annotation.Propagation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom annotation for declaration transaction management with AOP
 * Provides transaction boundaries, Logging and monitoring
 */

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface TransactionalOperation {

    /**
     * Transaction isolation level
     */
    IsolationLevel isolation() default IsolationLevel.DEFAULT;

    /***
     * Transaction propagation behavior
     */
    PropagationType propagation() default PropagationType.REQUIRED;

    /***
     * Whether this is a read-only transaction
     * Read-only transaction can be optimized by the database
     */
    boolean readOnly() default false;

    /***
     * Timeout for the Transaction in seconds
     * default is -1 (no timeout)
     */
    int timeout() default -1;

    /**
     * Exception classes that should NOT trigger rollback
     */
    Class<? extends Throwable>[] noRollbackFor() default {};

    /**
     * Description of the transaction for logging
     */
    String description() default "";

    /**
     * Transaction isolation levels
     */
    enum IsolationLevel{
        DEFAULT,             // Use database default
        READ_UNCOMMITTED,    // Lowest isolation ,allows dirty reads
        READ_COMMITTED,      // Prevents dirty reads
        REPEATED_READ,       // Prevents dirty and non-repeated reads
        SERIALIZABLE         // Highest isolation, prevents all anomalies
    }

    /**
     * Transaction propagation types
     */
    enum PropagationType {
        REQUIRED,          // Use existing transaction or create new one
        REQUIRED_NEW,      // Always create new transaction
        SUPPORTS,          // Use existing transaction if available
        NOT_SUPPORTED,     // Execute without transaction
        MANDATORY,         // Must Have existing transaction
        NEVER,             // Must not have transaction
        NESTED             // Execute within nested transaction
    }


}
