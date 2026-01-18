package com.employee.auth.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * Aspect for centarlized execution handling and logging 
 * Captures and logs exceptions across the application
 */

@Aspect
@Component
@Slf4j
public class ExceptionHandlingAspect {

    /**
     * After throwing advice for all controller methods
     */
    @AfterThrowing(
            pointcut = "execution(* com.employee.auth.controller..*(..))",
            throwing = "exception"
    )
    public void logControllerException(JoinPoint joinPoint, Throwable exception){
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className = signature.getDeclaringType().getSimpleName();
        String methodName = signature.getName();
        Object[] args = joinPoint.getArgs();
        
        log.error(" CONTROLLER EXECUTION in {}.{}(): {}", 
                className, methodName, exception.getMessage());
        log.error("Exception type:{}", exception.getClass().getSimpleName());
        log.error("Method arguments: {}", maskSensitiveArgs(args));
        log.error("Stack trace : {}", exception);
    }
    
    /**
     * After throwing advice for all service methods
     */
    @AfterThrowing(
            pointcut = "execution(* com.employee.auth.service..*(..))",
            throwing = "exception"
    )
    public void logServiceException(JoinPoint joinPoint, Throwable exception){
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className = signature.getDeclaringType().getSimpleName();
        String methodName = signature.getName();

        log.error(" SERVICE EXECUTION in {}.{}(): {}",
                className, methodName, exception.getMessage());
        log.error("Exception type:{}", exception.getClass().getSimpleName());
        log.error("Stack trace : {}", exception);
    }


    /**
     * After throwing advice for all repository methods
     */
    @AfterThrowing(
            pointcut = "execution(* com.employee.auth.repository..*(..))",
            throwing = "exception"
    )
    public void logRepositoryException(JoinPoint joinPoint, Throwable exception){
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className = signature.getDeclaringType().getSimpleName();
        String methodName = signature.getName();

        log.error(" REPOSITORY EXECUTION in {}.{}(): {}",
                className, methodName, exception.getMessage());
        log.error("Exception type:{}", exception.getClass().getSimpleName());

        //Log database-specific exception with more details

        if(exception.getClass().getName().contains("sql") ||
                exception.getClass().getName().contains("jpa") ||
                exception.getClass().getName().contains("hibernate")) {

            log.error("Database operation failed. Check database connectivity and query syntax.");
        }

        log.debug("Stack tarce:", exception);

    }

    /**
     * After throwing advice for security related exception
     */
    @AfterThrowing(
            pointcut = "execution(* com.employee.auth.config..*(..))",
            throwing = "exception"
    )
    public void logSecurityException(JoinPoint joinPoint, Throwable exception){
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className = signature.getDeclaringType().getSimpleName();
        String methodName = signature.getName();

        log.error(" SECURITY EXECUTION in {}.{}(): {}",
                className, methodName, exception.getMessage());
        log.error("Exception type:{}", exception.getClass().getSimpleName());

        //Log database-specific exception with more details

        if(exception.getClass().getName().contains("Security") ||
                exception.getClass().getName().contains("Authentication") ||
                exception.getClass().getName().contains("Authorization")) {

            log.error("SECURITY ALERT: Potential security breach attempt detected!");
        }
        log.debug("Stack tarce:", exception);
    }

    /**
     * Mask sensitive arguments in log
     */
    private String maskSensitiveArgs(Object[] args){
        if(args == null || args.length == 0) {
            return "[]";
        }

        return Arrays.stream(args)
                .map(arg -> {

                    if (arg == null) {
                        return null;
                    }
                    String argStr = arg.toString();
                    //Mask if it looks like sensitive data
                    if(argStr.toLowerCase().contains("pasword") ||
                       argStr.toLowerCase().contains("token") ||
                       argStr.toLowerCase().contains("secrete")) {
                        return "[MASKED]";
                    }
                    return argStr;
                })
                .toList()
                .toString();
    }
}
