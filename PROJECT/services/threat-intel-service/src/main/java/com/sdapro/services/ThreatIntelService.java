package com.sdapro.services;

import com.sdapro.shared.events.DomainEvents;
import com.sdapro.services.adapter.ThreatIntelProvider;
import com.sdapro.services.adapter.VirusTotalAdapter;
import com.sdapro.services.adapter.MISPAdapter;
import com.sdapro.services.proxy.CachingProxy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

/**
 * Service for enriching alerts with threat intelligence data.
 * RELATIONSHIPS:
 * - Uses: ThreatIntelProvider interface (composition - multiple provider implementations)
 * - Adapts: VirusTotalAdapter, MISPAdapter (composition - external service integration)
 * - Proxies: CachingProxy wraps providers for performance optimization
 * PATTERN: Adapter Pattern - adapts external threat intelligence services
 * PATTERN: Proxy Pattern - caching proxy for performance
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ThreatIntelService {
    
    // Composition: Uses different threat intelligence providers
    private final VirusTotalAdapter virusTotalAdapter;
    private final MISPAdapter mispAdapter;
    
    // Proxy: Caching proxy wraps adapters for performance
    private final CachingProxy cachingProxy;
    
    // Dependency: RabbitTemplate for event publishing
    private final RabbitTemplate rabbitTemplate;
    
    @RabbitListener(queues = "alert.ingested.queue")
    public void enrichThreatIntel(DomainEvents.AlertIngestedEvent event) {
        log.info("Enriching threat intel for alert: {} using adapters", event.alertId());
        
        // Query threat intelligence through adapters
        String virusTotalReputation = queryThreatIntel(virusTotalAdapter, event.alertId().toString());
        String mispReputation = queryThreatIntel(mispAdapter, event.alertId().toString());
        
        String combinedReputation = Math.max(
            Double.parseDouble(virusTotalReputation),
            Double.parseDouble(mispReputation)
        ) + "";
        
        DomainEvents.AlertEnrichedEvent enrichedEvent = new DomainEvents.AlertEnrichedEvent(
            event.alertId(),
            "UNKNOWN",
            combinedReputation,
            event.severity(),
            Instant.now()
        );
        
        rabbitTemplate.convertAndSend(
            "alert.events",
            DomainEvents.ALERT_ENRICHED,
            enrichedEvent
        );
        
        log.info("Threat intel enriched for alert: {} - VT: {}, MISP: {}", 
            event.alertId(), virusTotalReputation, mispReputation);
    }
    
    /**
     * Query threat intelligence through adapter
     */
    private String queryThreatIntel(ThreatIntelProvider provider, String indicator) {
        try {
            return cachingProxy.get(indicator, provider::queryReputation);
        } catch (Exception e) {
            log.warn("Failed to query {} for {}", provider.getClass().getSimpleName(), indicator);
            return "0.0";
        }
    }
}
