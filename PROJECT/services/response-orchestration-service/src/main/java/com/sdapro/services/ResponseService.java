package com.sdapro.services;

import com.sdapro.shared.events.DomainEvents;
import com.sdapro.services.strategy.ResponseStrategy;
import com.sdapro.services.strategy.AggressiveContainmentStrategy;
import com.sdapro.services.strategy.BalancedResponseStrategy;
import com.sdapro.services.strategy.WatchAndWaitStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;
import java.util.List;

/**
 * Service for orchestrating incident responses.
 * RELATIONSHIPS:
 * - Manages: ResponseStrategy interface (composition - uses different strategies at runtime)
 * - Implements: AggressiveContainmentStrategy, BalancedResponseStrategy, WatchAndWaitStrategy
 * - Uses: DomainEvents for event publishing
 * PATTERN: Strategy Pattern - selects response strategy based on severity
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ResponseService {
    
    // Composition: Service contains multiple strategy implementations
    private final AggressiveContainmentStrategy aggressiveStrategy;
    private final BalancedResponseStrategy balancedStrategy;
    private final WatchAndWaitStrategy watchStrategy;
    
    // Dependency: RabbitTemplate for event publishing
    private final RabbitTemplate rabbitTemplate;
    
    // Strategy selection based on severity
    private ResponseStrategy selectStrategy(String severity) {
        switch(severity.toUpperCase()) {
            case "CRITICAL": return aggressiveStrategy;
            case "HIGH": return balancedStrategy;
            default: return watchStrategy;
        }
    }
    
    @RabbitListener(queues = "incident.created.queue")
    public void executeResponse(DomainEvents.IncidentCreatedEvent event) {
        UUID actionId = UUID.randomUUID();
        log.info("Executing response for incident: {}", event.incidentId());
        
        // Select strategy based on severity
        ResponseStrategy strategy = selectStrategy(event.severity());
        List<String> actions = strategy.determineActions(event.severity(), "HIGH");
        
        DomainEvents.ResponseActionExecutedEvent responseEvent = new DomainEvents.ResponseActionExecutedEvent(
            actionId,
            event.incidentId(),
            "ORCHESTRATED",
            "SUCCESS",
            Instant.now()
        );
        
        rabbitTemplate.convertAndSend(
            "alert.events",
            DomainEvents.RESPONSE_ACTION_EXECUTED,
            responseEvent
        );
        
        log.info("Response executed: {} with actions: {}", actionId, actions);
    }
}
