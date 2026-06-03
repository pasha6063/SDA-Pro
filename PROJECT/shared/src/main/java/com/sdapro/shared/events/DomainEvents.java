package com.sdapro.shared.events;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

/**
 * Shared domain event schemas used by all services.
 * These are published to RabbitMQ and consumed by Observer subscribers.
 *
 * PATTERN: Observer — these events are the "notification" payload sent
 * from Subject (publishers) to Observers (subscribers).
 */
public class DomainEvents {

    public static final String EXCHANGE = "alert.events";

    // Routing keys
    public static final String ALERT_INGESTED           = "alert.ingested";
    public static final String ALERT_ENRICHED           = "alert.enriched";
    public static final String INCIDENT_CREATED         = "incident.created";
    public static final String INCIDENT_STATE_CHANGED   = "incident.state.changed";
    public static final String RESPONSE_ACTION_EXECUTED = "response.action.executed";
    public static final String THREAT_INTEL_UPDATED     = "threat.intel.updated";

    public static class AlertIngestedEvent implements Serializable {
        private static final long serialVersionUID = 1L;
        private final UUID alertId;
        private final String sourceType;
        private final String severity;
        private final Instant timestamp;

        public AlertIngestedEvent(UUID alertId, String sourceType, String severity, Instant timestamp) {
            this.alertId = alertId;
            this.sourceType = sourceType;
            this.severity = severity;
            this.timestamp = timestamp;
        }

        public UUID alertId() { return alertId; }
        public String sourceType() { return sourceType; }
        public String severity() { return severity; }
        public Instant timestamp() { return timestamp; }
    }

    public static class AlertEnrichedEvent implements Serializable {
        private static final long serialVersionUID = 2L;
        private final UUID alertId;
        private final String geoLocation;
        private final String reputationScore;
        private final String classifiedSeverity;
        private final Instant timestamp;

        public AlertEnrichedEvent(UUID alertId, String geoLocation, String reputationScore, String classifiedSeverity, Instant timestamp) {
            this.alertId = alertId;
            this.geoLocation = geoLocation;
            this.reputationScore = reputationScore;
            this.classifiedSeverity = classifiedSeverity;
            this.timestamp = timestamp;
        }

        public UUID alertId() { return alertId; }
        public String geoLocation() { return geoLocation; }
        public String reputationScore() { return reputationScore; }
        public String classifiedSeverity() { return classifiedSeverity; }
        public Instant timestamp() { return timestamp; }
    }

    public static class IncidentCreatedEvent implements Serializable {
        private static final long serialVersionUID = 3L;
        private final UUID incidentId;
        private final String title;
        private final String severity;
        private final Instant timestamp;

        public IncidentCreatedEvent(UUID incidentId, String title, String severity, Instant timestamp) {
            this.incidentId = incidentId;
            this.title = title;
            this.severity = severity;
            this.timestamp = timestamp;
        }

        public UUID incidentId() { return incidentId; }
        public String title() { return title; }
        public String severity() { return severity; }
        public Instant timestamp() { return timestamp; }
    }

    public static class IncidentStateChangedEvent implements Serializable {
        private static final long serialVersionUID = 4L;
        private final UUID incidentId;
        private final String previousState;
        private final String newState;
        private final String triggeredBy;
        private final Instant timestamp;

        public IncidentStateChangedEvent(UUID incidentId, String previousState, String newState, String triggeredBy, Instant timestamp) {
            this.incidentId = incidentId;
            this.previousState = previousState;
            this.newState = newState;
            this.triggeredBy = triggeredBy;
            this.timestamp = timestamp;
        }

        public UUID incidentId() { return incidentId; }
        public String previousState() { return previousState; }
        public String newState() { return newState; }
        public String triggeredBy() { return triggeredBy; }
        public Instant timestamp() { return timestamp; }
    }

    public static class ResponseActionExecutedEvent implements Serializable {
        private static final long serialVersionUID = 5L;
        private final UUID actionId;
        private final UUID incidentId;
        private final String actionType;
        private final String status;
        private final Instant timestamp;

        public ResponseActionExecutedEvent(UUID actionId, UUID incidentId, String actionType, String status, Instant timestamp) {
            this.actionId = actionId;
            this.incidentId = incidentId;
            this.actionType = actionType;
            this.status = status;
            this.timestamp = timestamp;
        }

        public UUID actionId() { return actionId; }
        public UUID incidentId() { return incidentId; }
        public String actionType() { return actionType; }
        public String status() { return status; }
        public Instant timestamp() { return timestamp; }
    }
}
