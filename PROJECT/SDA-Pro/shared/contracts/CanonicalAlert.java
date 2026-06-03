package com.sdapro.shared.contracts;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

/**
 * The canonical alert model — normalized format all adapters must produce.
 * PATTERN: Factory Method — AlertNormalizerFactory produces this type
 * PATTERN: Composite — SingleAlert wraps this data
 */
public class CanonicalAlert {
    private final UUID id;
    private final AlertSourceType sourceType;
    private final Severity severity;
    private final String sourceIp;
    private final String destinationIp;
    private final String description;
    private final Map<String, Object> rawAttributes;
    private final Instant detectedAt;
    private final Instant ingestedAt;

    public CanonicalAlert(
            UUID id,
            AlertSourceType sourceType,
            Severity severity,
            String sourceIp,
            String destinationIp,
            String description,
            Map<String, Object> rawAttributes,
            Instant detectedAt,
            Instant ingestedAt) {
        this.id = id;
        this.sourceType = sourceType;
        this.severity = severity;
        this.sourceIp = sourceIp;
        this.destinationIp = destinationIp;
        this.description = description;
        this.rawAttributes = rawAttributes;
        this.detectedAt = detectedAt;
        this.ingestedAt = ingestedAt;
    }

    public UUID id() {
        return id;
    }

    public AlertSourceType sourceType() {
        return sourceType;
    }

    public Severity severity() {
        return severity;
    }

    public String sourceIp() {
        return sourceIp;
    }

    public String destinationIp() {
        return destinationIp;
    }

    public String description() {
        return description;
    }

    public Map<String, Object> rawAttributes() {
        return rawAttributes;
    }

    public Instant detectedAt() {
        return detectedAt;
    }

    public Instant ingestedAt() {
        return ingestedAt;
    }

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
