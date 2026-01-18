package com.employee.audit.service;


import com.employee.audit.dto.AuditEvent;
import com.employee.audit.model.AuditLog;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * Event Consumer Service
 * Listens to audit events from kafka and Stores them in MogoDB
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class EventConsumerService {

    private final AuditService auditService;

    /**
     * Handle user audit events
     */
    @KafkaListener(topics = "user.aduit", groupId = "audit-service")
    public void handleUserAudit(AuditEvent event){

        log.info("Received user audit event:{} for user:{}",
                event.getAction(),
                event.getUsername());

        try {
            auditService.saveAuditLog(event);
            log.debug("successfully saved user audit log");
        } catch (Exception e){
            log.error("failed to save user audit log for action:{}", event.getAction(), e);
        }
    }


    /**
     * Handle employee audit events
     */
    @KafkaListener(topics = "employee.audit", groupId = "audit-service")
    public void handleEmployeeAudit(AuditEvent event) {
        log.info("Received employee audit event:{} for resource:{}",
                event.getAction(),
                event.getResourceId());

        try {
            auditService.saveAuditLog(event);
            log.debug("successfully saved employee audit log");
        } catch (Exception e){
            log.error("failed to save employee audit log for action:{}", event.getAction(), e);
        }
    }

    /**
     * Handle department audit events
     */
    @KafkaListener(topics = "department.audit", groupId = "audit-service")
    public void handleDepartmentAudit(AuditEvent event) {
        log.info("Received department audit event:{} for resource:{}",
                event.getAction(),
                event.getResourceId());

        try {
            auditService.saveAuditLog(event);
            log.debug("successfully saved department audit log");
        } catch (Exception e){
            log.error("failed to save department audit log for action:{}", event.getAction(), e);
        }
    }

    /**
     * Handle department audit events
     */
    @KafkaListener(topics = "secuirty.audit", groupId = "audit-service")
    public void handleSecurityAudit(AuditEvent event) {
        log.info("Received security audit event:{} from IP:{}",
                event.getAction(),
                event.getIpAddress());

        try {
            auditService.saveAuditLog(event);
            log.debug("successfully saved security audit log");
        } catch (Exception e){
            log.error("failed to save security audit log for action:{}", event.getAction(), e);
        }
    }
}
