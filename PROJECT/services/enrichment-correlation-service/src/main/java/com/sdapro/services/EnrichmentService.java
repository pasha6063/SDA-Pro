package com.sdapro.services;

import com.sdapro.shared.events.DomainEvents;
import com.sdapro.services.pipeline.EnrichmentPipeline;
import com.sdapro.services.pipeline.EnrichmentHandler;
import com.sdapro.services.pipeline.DeduplicationHandler;
import com.sdapro.services.pipeline.GeoIPHandler;
import com.sdapro.services.pipeline.ThreatIntelHandler;
import com.sdapro.services.pipeline.ClassificationHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

/**
 * Service for enriching alerts with additional context and intelligence.
 * RELATIONSHIPS:
 * - Uses: EnrichmentPipeline (composition - orchestrates handlers)
 * - Uses: EnrichmentHandler chain (composition - pipeline of handlers)
 * - Implements: DeduplicationHandler → GeoIPHandler → ThreatIntelHandler → ClassificationHandler
 * PATTERN: Chain of Responsibility - each handler processes alert and passes to next
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class EnrichmentService {
    
    // Composition: Uses EnrichmentPipeline which contains handler chain
    private final EnrichmentPipeline pipeline;
    
    // Composition: References to handler chain components for relationship visibility
    private final DeduplicationHandler deduplicationHandler;
    private final GeoIPHandler geoIPHandler;
    private final ThreatIntelHandler threatIntelHandler;
    private final ClassificationHandler classificationHandler;
    
    // Dependency: RabbitTemplate for event publishing
    private final RabbitTemplate rabbitTemplate;
    
    @RabbitListener(queues = "alert.ingested.queue")
    public void enrichAlert(DomainEvents.AlertIngestedEvent event) {
        log.info("Enriching alert: {} through pipeline handlers", event.alertId());
        
        // Process alert through chain of handlers
        EnrichmentHandler.AlertContext enrichedContext = pipeline.process(
            event.alertId().toString(),
            "0.0.0.0",
            event.severity()
        );
        
        DomainEvents.AlertEnrichedEvent enrichedEvent = new DomainEvents.AlertEnrichedEvent(
            event.alertId(),
            enrichedContext.geoLocation,
            enrichedContext.reputationScore,
            "MEDIUM",
            Instant.now()
        );
        
        rabbitTemplate.convertAndSend(
            "alert.events",
            DomainEvents.ALERT_ENRICHED,
            enrichedEvent
        );
        
        log.info("Alert enriched: {} - GeoLocation: {}, Reputation: {}", 
            event.alertId(), 
            enrichedContext.geoLocation,
            enrichedContext.reputationScore
        );
    }
}
