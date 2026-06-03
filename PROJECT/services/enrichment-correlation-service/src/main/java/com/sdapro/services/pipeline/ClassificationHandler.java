package com.sdapro.services.pipeline;

import org.springframework.stereotype.Component;

// PATTERN: Chain of Responsibility — Handler 4 (Classification)
// RATIONALE: Final handler. Classifies final severity using ALL enriched context.
// Has full picture (geoIP + reputation) that earlier handlers added.

@Component
public class ClassificationHandler extends EnrichmentHandler {

    @Override
    protected void doHandle(AlertContext alert) {
        System.out.println("[PATTERN: Chain of Responsibility] Handler 4: ClassificationHandler");

        // Use enriched context to make final classification
        if ("MALICIOUS".equals(alert.reputationScore)) {
            alert.severity = "CRITICAL";
            System.out.println("  → CRITICAL: Malicious IP confirmed");
        } else if (!"Internal Network".equals(alert.geoLocation) && "HIGH".equals(alert.severity)) {
            alert.severity = "HIGH";
            System.out.println("  → HIGH: External source with high severity");
        } else {
            System.out.println("  → Severity unchanged: " + alert.severity);
        }
        System.out.println("  → Classification complete. Final severity: " + alert.severity);
    }
}
