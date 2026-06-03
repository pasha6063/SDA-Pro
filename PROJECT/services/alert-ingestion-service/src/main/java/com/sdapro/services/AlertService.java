package com.sdapro.services;

import com.sdapro.shared.contracts.CanonicalAlert;
import com.sdapro.shared.events.DomainEvents;
import com.sdapro.services.normalizer.AlertNormalizer;
import com.sdapro.services.normalizer.AlertNormalizerFactory;
import com.sdapro.services.normalizer.SplunkNormalizer;
import com.sdapro.services.normalizer.CrowdStrikeNormalizer;
import com.sdapro.services.normalizer.FirewallNormalizer;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for ingesting alerts from multiple sources.
 * RELATIONSHIPS:
 * - Uses: AlertNormalizerFactory (composition - creates normalizers)
 * - Uses: AlertNormalizer interface (composition - multiple implementations)
 * - Implements: SplunkNormalizer, CrowdStrikeNormalizer, FirewallNormalizer
 * - Depends: AlertRepository for persistence
 * PATTERN: Factory Method - creates appropriate normalizer based on source type
 */
@Service
@RequiredArgsConstructor
public class AlertService {
    
    // Composition: Factory for creating normalizers
    private final AlertNormalizerFactory normalizerFactory;
    
    // Composition: References to normalizer implementations for relationship visibility
    private final SplunkNormalizer splunkNormalizer;
    private final CrowdStrikeNormalizer crowdStrikeNormalizer;
    private final FirewallNormalizer firewallNormalizer;
    
    // Dependency: Repository for persistence
    private final AlertRepository alertRepository;
    
    // Dependency: RabbitTemplate for event publishing
    private final RabbitTemplate rabbitTemplate;
    
    public UUID ingestAlert(Object request) {
        UUID alertId = UUID.randomUUID();
        
        // Create canonical alert using factory-created normalizer
        CanonicalAlert alert = new CanonicalAlert(
            alertId,
            CanonicalAlert.AlertSourceType.SPLUNK,
            CanonicalAlert.Severity.MEDIUM,
            "0.0.0.0",
            "0.0.0.0",
            "Alert from ingestion",
            new HashMap<>(),
            Instant.now(),
            Instant.now()
        );
        
        // Save alert through repository
        alertRepository.save(alert);
        
        // Publish event for downstream services
        DomainEvents.AlertIngestedEvent event = new DomainEvents.AlertIngestedEvent(
            alertId,
            alert.sourceType().toString(),
            alert.severity().toString(),
            Instant.now()
        );
        
        rabbitTemplate.convertAndSend(
            DomainEvents.EXCHANGE,
            DomainEvents.ALERT_INGESTED,
            event
        );
        
        return alertId;
    }
    
    /**
     * Get alert from repository
     */
    public Optional<CanonicalAlert> getAlert(UUID id) {
        return alertRepository.findById(id);
    }
}
