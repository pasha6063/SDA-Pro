package com.sdapro.services.normalizer;

import com.fasterxml.jackson.databind.JsonNode;
import java.time.Instant;
import java.util.UUID;

// PATTERN: Factory Method — Product Interface
// RATIONALE: All sources produce different JSON. One interface makes them interchangeable.

public interface AlertNormalizer {
    CanonicalAlert normalize(JsonNode rawPayload);
    boolean supports(String sourceType);

    record CanonicalAlert(
        UUID id, String sourceType, String severity,
        String sourceIp, String description,
        Instant detectedAt, Instant ingestedAt
    ) {}
}
