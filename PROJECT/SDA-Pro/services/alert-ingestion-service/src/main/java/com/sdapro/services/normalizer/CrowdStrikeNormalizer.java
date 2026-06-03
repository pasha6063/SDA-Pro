package com.sdapro.services.normalizer;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Component;
import java.time.Instant;
import java.util.UUID;

// PATTERN: Factory Method — Concrete Product (CrowdStrike)
// RATIONALE: CrowdStrike sends {"SeverityName":"HIGH","LocalIP":"...","Technique":"..."}
// Different fields than Splunk — this normalizer handles CrowdStrike only.

@Component
public class CrowdStrikeNormalizer implements AlertNormalizer {

    @Override
    public CanonicalAlert normalize(JsonNode raw) {
        System.out.println("[PATTERN: Factory Method] CrowdStrikeNormalizer.normalize() called");
        return new CanonicalAlert(
            UUID.randomUUID(), "CROWDSTRIKE",
            raw.path("SeverityName").asText("LOW").toUpperCase(),
            raw.path("LocalIP").asText("0.0.0.0"),
            raw.path("Technique").asText("CrowdStrike detection"),
            Instant.now(), Instant.now()
        );
    }

    @Override
    public boolean supports(String sourceType) { return "CROWDSTRIKE".equalsIgnoreCase(sourceType); }
}
