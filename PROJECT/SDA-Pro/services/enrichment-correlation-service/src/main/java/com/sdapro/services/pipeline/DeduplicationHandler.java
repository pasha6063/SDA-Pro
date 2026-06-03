package com.sdapro.services.pipeline;

import org.springframework.stereotype.Component;
import java.util.HashSet;
import java.util.Set;

// PATTERN: Chain of Responsibility — Handler 1 (Deduplication)
// RATIONALE: First in chain. Checks if we already saw this alert.
// If duplicate, marks it and chain still continues (audit trail).

@Component
public class DeduplicationHandler extends EnrichmentHandler {

    private final Set<String> seenAlerts = new HashSet<>(); // simple in-memory cache

    @Override
    protected void doHandle(AlertContext alert) {
        System.out.println("[PATTERN: Chain of Responsibility] Handler 1: DeduplicationHandler");
        if (seenAlerts.contains(alert.alertId)) {
            alert.isDuplicate = true;
            System.out.println("  → DUPLICATE alert detected: " + alert.alertId);
        } else {
            seenAlerts.add(alert.alertId);
            System.out.println("  → Alert is new, passing to next handler");
        }
    }
}
