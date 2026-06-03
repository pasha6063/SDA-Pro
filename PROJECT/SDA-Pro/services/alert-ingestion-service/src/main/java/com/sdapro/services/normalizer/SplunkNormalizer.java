package com.sdapro.services.normalizer;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Component;
import java.time.Instant;
import java.util.UUID;

// PATTERN: Factory Method — Concrete Product (Splunk)
// RATIONALE: Splunk sends {"result":{"severity":"HIGH","src_ip":"1.2.3.4","message":"..."}}
// This class knows ONLY Splunk format. The factory picks it when sourceType=SPLUNK.

@Component
public class SplunkNormalizer implements AlertNormalizer {

    @Override
    public CanonicalAlert normalize(JsonNode raw) {
        System.out.println("[PATTERN: Factory Method] SplunkNormalizer.normalize() called");
        return new CanonicalAlert(
            UUID.randomUUID(), "SPLUNK",
            raw.path("result").path("severity").asText("MEDIUM").toUpperCase(),
            raw.path("result").path("src_ip").asText("0.0.0.0"),
            raw.path("result").path("message").asText("Splunk alert"),
            Instant.now(), Instant.now()
        );
    }

    @Override
    public boolean supports(String sourceType) { return "SPLUNK".equalsIgnoreCase(sourceType); }
}
