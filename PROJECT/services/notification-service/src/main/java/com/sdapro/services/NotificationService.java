package com.sdapro.services;

import com.sdapro.shared.events.DomainEvents;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {
    
    @RabbitListener(queues = "response.executed.queue")
    public void sendNotification(DomainEvents.ResponseActionExecutedEvent event) {
        log.info("Sending notification for action: {}", event.actionId());
        log.info("Incident {}: Action {} - {}", event.incidentId(), event.actionType(), event.status());
    }
}
