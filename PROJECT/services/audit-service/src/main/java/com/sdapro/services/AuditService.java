package com.sdapro.services;

import com.sdapro.shared.events.DomainEvents;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuditService {
    
    @RabbitListener(queues = "audit.queue")
    public void logAuditEvent(Object event) {
        log.info("[AUDIT] Event logged: {}", event);
    }
}
