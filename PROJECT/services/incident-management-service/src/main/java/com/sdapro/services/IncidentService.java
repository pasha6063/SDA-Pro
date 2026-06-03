package com.sdapro.services;

import com.sdapro.shared.events.DomainEvents;
import com.sdapro.domain.state.IncidentState;
import com.sdapro.domain.state.NewState;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

/**
 * Service for managing incidents across their lifecycle.
 * RELATIONSHIPS:
 * - Manages: IncidentState (composition - incident has a state)
 * - Uses: DomainEvents for event publishing
 * - Depends: RabbitTemplate for messaging
 * PATTERN: State Pattern - Incident delegates behavior to state objects
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class IncidentService {
    
    // Composition: IncidentService manages state transitions
    private IncidentState currentState = new NewState();
    
    // Dependency: RabbitTemplate for event publishing
    private final RabbitTemplate rabbitTemplate;
    
    @RabbitListener(queues = "alert.enriched.queue")
    public void createIncident(DomainEvents.AlertEnrichedEvent event) {
        UUID incidentId = UUID.randomUUID();
        log.info("Creating incident from alert: {}", event.alertId());
        
        DomainEvents.IncidentCreatedEvent incidentEvent = new DomainEvents.IncidentCreatedEvent(
            incidentId,
            "Incident for alert " + event.alertId(),
            event.classifiedSeverity(),
            Instant.now()
        );
        
        rabbitTemplate.convertAndSend(
            "alert.events",
            DomainEvents.INCIDENT_CREATED,
            incidentEvent
        );
        
        log.info("Incident created: {}", incidentId);
    }

    /**
     * Demonstrates State Pattern - changes behavior based on current state
     */
    public void handleIncident(Object incident) {
        currentState.beginTriage(incident);
    }
}
