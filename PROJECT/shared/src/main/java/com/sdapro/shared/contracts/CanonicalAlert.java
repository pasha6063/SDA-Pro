package com.sdapro.shared.contracts;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

/**
 * The canonical alert model — normalized format all adapters must produce.
 * PATTERN: Factory Method — AlertNormalizerFactory produces this type
 * PATTERN: Composite — SingleAlert wraps this data
 */
public record CanonicalAlert(
    UUID id,
    AlertSourceType sourceType,
    Severity severity,
    String sourceIp,
    String destinationIp,
    String description,
    Map<String, Object> rawAttributes,
    Instant detectedAt,
    Instant ingestedAt
) {
    public enum AlertSourceType {
        SPLUNK, CROWDSTRIKE, FIREWALL, CLOUD_SIEM, THREAT_FEED
    }

    public enum Severity {
        LOW, MEDIUM, HIGH, CRITICAL;

        public boolean isHigherThan(Severity other) {
            return this.ordinal() > other.ordinal();
        }
    }
}
