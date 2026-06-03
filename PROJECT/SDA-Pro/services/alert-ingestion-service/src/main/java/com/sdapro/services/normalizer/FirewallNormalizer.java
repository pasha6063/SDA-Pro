package com.sdapro.services.normalizer;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Component;
import java.time.Instant;
import java.util.UUID;

// PATTERN: Factory Method — Concrete Product (Firewall)
// RATIONALE: Firewall syslog sends {"level":"HIGH","src":"1.2.3.4","msg":"..."}

@Component
public class FirewallNormalizer implements AlertNormalizer {

    @Override
    public CanonicalAlert normalize(JsonNode raw) {
        System.out.println("[PATTERN: Factory Method] FirewallNormalizer.normalize() called");
        return new CanonicalAlert(
            UUID.randomUUID(), "FIREWALL",
            raw.path("level").asText("LOW").toUpperCase(),
            raw.path("src").asText("0.0.0.0"),
            raw.path("msg").asText("Firewall alert"),
            Instant.now(), Instant.now()
        );
    }

    @Override
    public boolean supports(String sourceType) { return "FIREWALL".equalsIgnoreCase(sourceType); }
}
