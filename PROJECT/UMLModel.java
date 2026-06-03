/**
 * ============================================================================
 * SDA-Pro (Security Incident Response & Threat Mitigation Platform)
 * Comprehensive UML Model - All Classes, Interfaces, and Relationships
 * 
 * This file consolidates all important classes from:
 * - middleware, event-bus, shared, services, publisher, subscriber, contracts, events, commons
 * 
 * Preserved Relationships:
 * - Inheritance (extends)
 * - Interface implementation (implements)
 * - Aggregation, Composition, Dependency Injection
 * - Associations between classes
 * 
 * Design Patterns Implemented:
 * 1. Factory Method        - AlertNormalizerFactory
 * 2. Observer              - EventBusPublisher, EventObserver
 * 3. Adapter               - ThreatIntelProvider, VirusTotalAdapter, MISPAdapter
 * 4. Proxy                 - CachingProxy
 * 5. Decorator             - ResponseAction, decorators
 * 6. Facade                - IncidentResponseFacade
 * 7. Strategy              - ResponseStrategy, strategies
 * 8. State                 - IncidentState, state implementations
 * 9. Chain of Responsibility - EnrichmentHandler, handler chain
 * 10. Singleton            - EventBusPublisher, single instance
 * ============================================================================
 */

// ============================================================================
// PACKAGE: com.sdapro.shared.contracts
// ============================================================================

/**
 * PATTERN: Composite, Factory Method — Canonical Alert Model
 * Normalized format all adapters must produce
 */
public class CanonicalAlert {
    private final java.util.UUID id;
    private final AlertSourceType sourceType;
    private final Severity severity;
    private final String sourceIp;
    private final String destinationIp;
    private final String description;
    private final java.util.Map<String, Object> rawAttributes;
    private final java.time.Instant detectedAt;
    private final java.time.Instant ingestedAt;

    public CanonicalAlert(
        java.util.UUID id, AlertSourceType sourceType, Severity severity,
        String sourceIp, String destinationIp, String description,
        java.util.Map<String, Object> rawAttributes,
        java.time.Instant detectedAt, java.time.Instant ingestedAt
    ) {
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

    public java.util.UUID id() { return id; }
    public AlertSourceType sourceType() { return sourceType; }
    public Severity severity() { return severity; }
    public String sourceIp() { return sourceIp; }
    public String destinationIp() { return destinationIp; }
    public String description() { return description; }
    public java.util.Map<String, Object> rawAttributes() { return rawAttributes; }
    public java.time.Instant detectedAt() { return detectedAt; }
    public java.time.Instant ingestedAt() { return ingestedAt; }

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


// ============================================================================
// PACKAGE: com.sdapro.shared.events
// ============================================================================

/**
 * PATTERN: Observer — Event Classes
 * Published to RabbitMQ and consumed by subscribers
 */
public class DomainEvents {
    public static final String EXCHANGE = "alert.events";
    public static final String ALERT_INGESTED           = "alert.ingested";
    public static final String ALERT_ENRICHED           = "alert.enriched";
    public static final String INCIDENT_CREATED         = "incident.created";
    public static final String INCIDENT_STATE_CHANGED   = "incident.state.changed";
    public static final String RESPONSE_ACTION_EXECUTED = "response.action.executed";
    public static final String THREAT_INTEL_UPDATED     = "threat.intel.updated";

    public static class AlertIngestedEvent implements java.io.Serializable {
        private static final long serialVersionUID = 1L;
        private final java.util.UUID alertId;
        private final String sourceType;
        private final String severity;
        private final java.time.Instant timestamp;

        public AlertIngestedEvent(java.util.UUID alertId, String sourceType, String severity, java.time.Instant timestamp) {
            this.alertId = alertId;
            this.sourceType = sourceType;
            this.severity = severity;
            this.timestamp = timestamp;
        }

        public java.util.UUID alertId() { return alertId; }
        public String sourceType() { return sourceType; }
        public String severity() { return severity; }
        public java.time.Instant timestamp() { return timestamp; }
    }

    public static class AlertEnrichedEvent implements java.io.Serializable {
        private static final long serialVersionUID = 2L;
        private final java.util.UUID alertId;
        private final String geoLocation;
        private final String reputationScore;
        private final String classifiedSeverity;
        private final java.time.Instant timestamp;

        public AlertEnrichedEvent(java.util.UUID alertId, String geoLocation, String reputationScore, String classifiedSeverity, java.time.Instant timestamp) {
            this.alertId = alertId;
            this.geoLocation = geoLocation;
            this.reputationScore = reputationScore;
            this.classifiedSeverity = classifiedSeverity;
            this.timestamp = timestamp;
        }

        public java.util.UUID alertId() { return alertId; }
        public String geoLocation() { return geoLocation; }
        public String reputationScore() { return reputationScore; }
        public String classifiedSeverity() { return classifiedSeverity; }
        public java.time.Instant timestamp() { return timestamp; }
    }

    public static class IncidentCreatedEvent implements java.io.Serializable {
        private static final long serialVersionUID = 3L;
        private final java.util.UUID incidentId;
        private final String title;
        private final String severity;
        private final java.time.Instant timestamp;

        public IncidentCreatedEvent(java.util.UUID incidentId, String title, String severity, java.time.Instant timestamp) {
            this.incidentId = incidentId;
            this.title = title;
            this.severity = severity;
            this.timestamp = timestamp;
        }

        public java.util.UUID incidentId() { return incidentId; }
        public String title() { return title; }
        public String severity() { return severity; }
        public java.time.Instant timestamp() { return timestamp; }
    }

    public static class IncidentStateChangedEvent implements java.io.Serializable {
        private static final long serialVersionUID = 4L;
        private final java.util.UUID incidentId;
        private final String previousState;
        private final String newState;
        private final String triggeredBy;
        private final java.time.Instant timestamp;

        public IncidentStateChangedEvent(java.util.UUID incidentId, String previousState, String newState, String triggeredBy, java.time.Instant timestamp) {
            this.incidentId = incidentId;
            this.previousState = previousState;
            this.newState = newState;
            this.triggeredBy = triggeredBy;
            this.timestamp = timestamp;
        }

        public java.util.UUID incidentId() { return incidentId; }
        public String previousState() { return previousState; }
        public String newState() { return newState; }
        public String triggeredBy() { return triggeredBy; }
        public java.time.Instant timestamp() { return timestamp; }
    }

    public static class ResponseActionExecutedEvent implements java.io.Serializable {
        private static final long serialVersionUID = 5L;
        private final java.util.UUID actionId;
        private final java.util.UUID incidentId;
        private final String actionType;
        private final String status;
        private final java.time.Instant timestamp;

        public ResponseActionExecutedEvent(java.util.UUID actionId, java.util.UUID incidentId, String actionType, String status, java.time.Instant timestamp) {
            this.actionId = actionId;
            this.incidentId = incidentId;
            this.actionType = actionType;
            this.status = status;
            this.timestamp = timestamp;
        }

        public java.util.UUID actionId() { return actionId; }
        public java.util.UUID incidentId() { return incidentId; }
        public String actionType() { return actionType; }
        public String status() { return status; }
        public java.time.Instant timestamp() { return timestamp; }
    }
}


// ============================================================================
// PACKAGE: com.sdapro.publisher
// PACKAGE: com.sdapro.subscribers
// ============================================================================

/**
 * PATTERN: Observer, Singleton
 * Event Bus - Central publish/subscribe mechanism
 */
public class EventBusPublisher {
    private static EventBusPublisher instance;
    private final java.util.Map<String, java.util.List<EventObserver>> subscribers = new java.util.HashMap<>();

    private EventBusPublisher() {}

    public static synchronized EventBusPublisher getInstance() {
        if (instance == null) {
            instance = new EventBusPublisher();
        }
        return instance;
    }

    public void subscribe(String eventType, EventObserver observer) {
        subscribers.computeIfAbsent(eventType, k -> new java.util.ArrayList<>()).add(observer);
    }

    public void publish(String eventType, java.util.Map<String, Object> eventData) {
        java.util.List<EventObserver> obs = subscribers.getOrDefault(eventType, java.util.List.of());
        for (EventObserver o : obs) {
            o.update(eventType, eventData);
        }
    }

    public interface EventObserver {
        String getObserverId();
        void update(String eventType, java.util.Map<String, Object> data);
    }
}

/**
 * PATTERN: Observer — Concrete Observer Implementations
 */
public class AuditEventLogger implements EventBusPublisher.EventObserver {
    @Override
    public String getObserverId() { return "AuditEventLogger"; }
    
    @Override
    public void update(String eventType, java.util.Map<String, Object> data) {}
}

public class NotificationDispatcher implements EventBusPublisher.EventObserver {
    @Override
    public String getObserverId() { return "NotificationDispatcher"; }
    
    @Override
    public void update(String eventType, java.util.Map<String, Object> data) {}
}

public class DashboardUpdater implements EventBusPublisher.EventObserver {
    @Override
    public String getObserverId() { return "DashboardUpdater"; }
    
    @Override
    public void update(String eventType, java.util.Map<String, Object> data) {}
}


// ============================================================================
// PACKAGE: com.sdapro.event_bus
// ============================================================================

/**
 * RabbitMQ Event Bus Configuration
 * Declares queues, exchanges, and bindings
 */
public class EventBusConfiguration {
    // Direct Exchange for routing events
    // Queues: alert.ingested, alert.enriched, incident.created, response.executed, audit
    // Bindings connect queues to exchange with routing keys
}


// ============================================================================
// PACKAGE: com.sdapro.services (Alert Ingestion Service)
// ============================================================================

/**
 * PATTERN: Repository
 * Persistence layer for alerts
 */
public class AlertRepository {
    private final java.util.Map<java.util.UUID, CanonicalAlert> alerts = new java.util.HashMap<>();
    
    public void save(CanonicalAlert alert) {
        alerts.put(alert.id(), alert);
    }
    
    public java.util.Optional<CanonicalAlert> findById(java.util.UUID id) {
        return java.util.Optional.ofNullable(alerts.get(id));
    }
    
    public java.util.List<CanonicalAlert> findAll() {
        return new java.util.ArrayList<>(alerts.values());
    }
}

/**
 * PATTERN: Factory Method — Product Interface
 * All alert sources must implement this interface
 */
public interface AlertNormalizer {
    CanonicalAlert normalize(com.fasterxml.jackson.databind.JsonNode rawPayload);
    boolean supports(String sourceType);
}

/**
 * PATTERN: Factory Method — Concrete Products
 */
public class SplunkNormalizer implements AlertNormalizer {
    @Override
    public CanonicalAlert normalize(com.fasterxml.jackson.databind.JsonNode rawPayload) {
        return null; // Implementation removed for UML clarity
    }
    
    @Override
    public boolean supports(String sourceType) {
        return "SPLUNK".equals(sourceType);
    }
}

public class CrowdStrikeNormalizer implements AlertNormalizer {
    @Override
    public CanonicalAlert normalize(com.fasterxml.jackson.databind.JsonNode rawPayload) {
        return null;
    }
    
    @Override
    public boolean supports(String sourceType) {
        return "CROWDSTRIKE".equals(sourceType);
    }
}

public class FirewallNormalizer implements AlertNormalizer {
    @Override
    public CanonicalAlert normalize(com.fasterxml.jackson.databind.JsonNode rawPayload) {
        return null;
    }
    
    @Override
    public boolean supports(String sourceType) {
        return "FIREWALL".equals(sourceType);
    }
}

/**
 * PATTERN: Factory Method — Creator
 * Creates appropriate normalizer based on source type
 */
public class AlertNormalizerFactory {
    private final java.util.List<AlertNormalizer> normalizers = new java.util.ArrayList<>();
    
    public AlertNormalizerFactory(
        SplunkNormalizer splunk,
        CrowdStrikeNormalizer crowdStrike,
        FirewallNormalizer firewall
    ) {
        normalizers.add(splunk);
        normalizers.add(crowdStrike);
        normalizers.add(firewall);
    }
    
    public AlertNormalizer getNormalizer(String sourceType) {
        return normalizers.stream()
            .filter(n -> n.supports(sourceType))
            .findFirst()
            .orElse(null);
    }
}

/**
 * PATTERN: Factory Method — Client Service
 * Uses factory to create normalizers
 */
public class AlertService {
    // Composition: Factory creates normalizers
    private final AlertNormalizerFactory normalizerFactory;
    
    // Composition: References to normalizer implementations for relationship visibility
    private final SplunkNormalizer splunkNormalizer;
    private final CrowdStrikeNormalizer crowdStrikeNormalizer;
    private final FirewallNormalizer firewallNormalizer;
    
    // Dependency: Repository for persistence
    private final AlertRepository alertRepository;
    
    // Dependency: RabbitTemplate for event publishing
    private final org.springframework.amqp.rabbit.core.RabbitTemplate rabbitTemplate;
    
    public AlertService(
        AlertNormalizerFactory factory,
        SplunkNormalizer splunk,
        CrowdStrikeNormalizer crowdStrike,
        FirewallNormalizer firewall,
        AlertRepository repository,
        org.springframework.amqp.rabbit.core.RabbitTemplate template
    ) {
        this.normalizerFactory = factory;
        this.splunkNormalizer = splunk;
        this.crowdStrikeNormalizer = crowdStrike;
        this.firewallNormalizer = firewall;
        this.alertRepository = repository;
        this.rabbitTemplate = template;
    }
    
    public java.util.UUID ingestAlert(Object request) {
        return null;
    }
    
    public java.util.Optional<CanonicalAlert> getAlert(java.util.UUID id) {
        return alertRepository.findById(id);
    }
}


// ============================================================================
// PACKAGE: com.sdapro.services (Enrichment Correlation Service)
// ============================================================================

/**
 * PATTERN: Chain of Responsibility — Abstract Handler
 * Each enrichment step (dedup, geoIP, threat intel, classification) is independent
 */
public abstract class EnrichmentHandler {
    private EnrichmentHandler nextHandler;

    public EnrichmentHandler setNext(EnrichmentHandler next) {
        this.nextHandler = next;
        return next;
    }

    public void handle(AlertContext alert) {
        doHandle(alert);
        if (nextHandler != null) {
            nextHandler.handle(alert);
        }
    }

    protected abstract void doHandle(AlertContext alert);

    public static class AlertContext {
        public String alertId;
        public String sourceIp;
        public String severity;
        public String geoLocation = "Unknown";
        public String reputationScore = "Unknown";
        public String assetOwner = "Unknown";
        public boolean isDuplicate = false;

        public AlertContext(String alertId, String sourceIp, String severity) {
            this.alertId = alertId;
            this.sourceIp = sourceIp;
            this.severity = severity;
        }
    }
}

/**
 * PATTERN: Chain of Responsibility — Handler 1: Deduplication
 */
public class DeduplicationHandler extends EnrichmentHandler {
    private final java.util.Set<String> seenAlerts = new java.util.HashSet<>();

    @Override
    protected void doHandle(AlertContext alert) {}
}

/**
 * PATTERN: Chain of Responsibility — Handler 2: GeoIP Enrichment
 */
public class GeoIPHandler extends EnrichmentHandler {
    @Override
    protected void doHandle(AlertContext alert) {}
}

/**
 * PATTERN: Chain of Responsibility — Handler 3: Threat Intelligence
 */
public class ThreatIntelHandler extends EnrichmentHandler {
    @Override
    protected void doHandle(AlertContext alert) {}
}

/**
 * PATTERN: Chain of Responsibility — Handler 4: Classification
 */
public class ClassificationHandler extends EnrichmentHandler {
    @Override
    protected void doHandle(AlertContext alert) {}
}

/**
 * PATTERN: Chain of Responsibility — Pipeline Assembler
 * Assembles handlers in correct order
 */
public class EnrichmentPipeline {
    private final DeduplicationHandler dedup;
    private final GeoIPHandler geoIP;
    private final ThreatIntelHandler threatIntel;
    private final ClassificationHandler classification;

    public EnrichmentPipeline(
        DeduplicationHandler dedup,
        GeoIPHandler geoIP,
        ThreatIntelHandler threatIntel,
        ClassificationHandler classification
    ) {
        this.dedup = dedup;
        this.geoIP = geoIP;
        this.threatIntel = threatIntel;
        this.classification = classification;
        
        // Wire the chain: dedup → geoIP → threatIntel → classification
        dedup.setNext(geoIP).setNext(threatIntel).setNext(classification);
    }

    public EnrichmentHandler.AlertContext process(String alertId, String sourceIp, String severity) {
        EnrichmentHandler.AlertContext ctx = new EnrichmentHandler.AlertContext(alertId, sourceIp, severity);
        dedup.handle(ctx);
        return ctx;
    }
}

/**
 * PATTERN: Chain of Responsibility — Client Service
 */
public class EnrichmentService {
    // Composition: Uses EnrichmentPipeline which orchestrates handlers
    private final EnrichmentPipeline pipeline;
    
    // Composition: References to handler chain components
    private final DeduplicationHandler deduplicationHandler;
    private final GeoIPHandler geoIPHandler;
    private final ThreatIntelHandler threatIntelHandler;
    private final ClassificationHandler classificationHandler;
    
    // Dependency: RabbitTemplate for event publishing
    private final org.springframework.amqp.rabbit.core.RabbitTemplate rabbitTemplate;
    
    public EnrichmentService(
        EnrichmentPipeline pipeline,
        DeduplicationHandler dedup,
        GeoIPHandler geoIP,
        ThreatIntelHandler threatIntel,
        ClassificationHandler classification,
        org.springframework.amqp.rabbit.core.RabbitTemplate template
    ) {
        this.pipeline = pipeline;
        this.deduplicationHandler = dedup;
        this.geoIPHandler = geoIP;
        this.threatIntelHandler = threatIntel;
        this.classificationHandler = classification;
        this.rabbitTemplate = template;
    }
    
    public void enrichAlert(DomainEvents.AlertIngestedEvent event) {}
}


// ============================================================================
// PACKAGE: com.sdapro.services (Threat Intelligence Service)
// ============================================================================

/**
 * PATTERN: Adapter — Target Interface
 * Standard interface for all threat intelligence providers
 */
public interface ThreatIntelProvider {
    String checkReputation(String indicator, String type);
}

/**
 * PATTERN: Adapter — Concrete Adapter 1: VirusTotal
 */
public class VirusTotalAdapter implements ThreatIntelProvider {
    @Override
    public String checkReputation(String indicator, String type) {
        return null;
    }
    
    public String queryReputation(String indicator) {
        return null;
    }
}

/**
 * PATTERN: Adapter — Concrete Adapter 2: MISP
 */
public class MISPAdapter implements ThreatIntelProvider {
    @Override
    public String checkReputation(String indicator, String type) {
        return null;
    }
    
    public String queryReputation(String indicator) {
        return null;
    }
}

/**
 * PATTERN: Proxy — Caching Proxy
 * Wraps threat intel providers for performance
 */
public class CachingProxy {
    private final java.util.Map<String, String> cache = new java.util.HashMap<>();

    public String get(String key, java.util.function.Function<String, String> provider) {
        return cache.computeIfAbsent(key, k -> provider.apply(k));
    }
}

/**
 * PATTERN: Adapter + Proxy — Client Service
 */
public class ThreatIntelService {
    // Composition: Uses different threat intelligence providers
    private final VirusTotalAdapter virusTotalAdapter;
    private final MISPAdapter mispAdapter;
    
    // Proxy: Caching proxy wraps adapters for performance
    private final CachingProxy cachingProxy;
    
    // Dependency: RabbitTemplate for event publishing
    private final org.springframework.amqp.rabbit.core.RabbitTemplate rabbitTemplate;
    
    public ThreatIntelService(
        VirusTotalAdapter virusTotal,
        MISPAdapter misp,
        CachingProxy proxy,
        org.springframework.amqp.rabbit.core.RabbitTemplate template
    ) {
        this.virusTotalAdapter = virusTotal;
        this.mispAdapter = misp;
        this.cachingProxy = proxy;
        this.rabbitTemplate = template;
    }
    
    public void enrichThreatIntel(DomainEvents.AlertIngestedEvent event) {}
    
    private String queryThreatIntel(ThreatIntelProvider provider, String indicator) {
        return null;
    }
}


// ============================================================================
// PACKAGE: com.sdapro.services (Incident Management Service)
// ============================================================================

/**
 * PATTERN: State — Interface
 * Incident behaves differently based on its current state
 */
public interface IncidentState {
    String getName();
    void beginTriage(Object incident);
    void initiateContainment(Object incident);
    void beginEradication(Object incident);
    void beginRecovery(Object incident);
    void close(Object incident);
}

/**
 * PATTERN: State — Concrete State 1: New
 */
public class NewState implements IncidentState {
    @Override
    public String getName() { return "NEW"; }
    
    @Override
    public void beginTriage(Object incident) {}
    
    @Override
    public void initiateContainment(Object incident) {}
    
    @Override
    public void beginEradication(Object incident) {}
    
    @Override
    public void beginRecovery(Object incident) {}
    
    @Override
    public void close(Object incident) {}
}

/**
 * PATTERN: State — Concrete State 2: Under Triage
 */
public class UnderTriageState implements IncidentState {
    @Override
    public String getName() { return "UNDER_TRIAGE"; }
    
    @Override
    public void beginTriage(Object incident) {}
    
    @Override
    public void initiateContainment(Object incident) {}
    
    @Override
    public void beginEradication(Object incident) {}
    
    @Override
    public void beginRecovery(Object incident) {}
    
    @Override
    public void close(Object incident) {}
}

/**
 * PATTERN: State — Concrete State 3: Containment
 */
public class ContainmentState implements IncidentState {
    @Override
    public String getName() { return "CONTAINMENT"; }
    
    @Override
    public void beginTriage(Object incident) {}
    
    @Override
    public void initiateContainment(Object incident) {}
    
    @Override
    public void beginEradication(Object incident) {}
    
    @Override
    public void beginRecovery(Object incident) {}
    
    @Override
    public void close(Object incident) {}
}

/**
 * PATTERN: State — Concrete State 4: Eradication
 */
public class EradicationState implements IncidentState {
    @Override
    public String getName() { return "ERADICATION"; }
    
    @Override
    public void beginTriage(Object incident) {}
    
    @Override
    public void initiateContainment(Object incident) {}
    
    @Override
    public void beginEradication(Object incident) {}
    
    @Override
    public void beginRecovery(Object incident) {}
    
    @Override
    public void close(Object incident) {}
}

/**
 * PATTERN: State — Concrete State 5: Recovery
 */
public class RecoveryState implements IncidentState {
    @Override
    public String getName() { return "RECOVERY"; }
    
    @Override
    public void beginTriage(Object incident) {}
    
    @Override
    public void initiateContainment(Object incident) {}
    
    @Override
    public void beginEradication(Object incident) {}
    
    @Override
    public void beginRecovery(Object incident) {}
    
    @Override
    public void close(Object incident) {}
}

/**
 * PATTERN: State — Concrete State 6: Post-Incident Review
 */
public class PostIncidentReviewState implements IncidentState {
    @Override
    public String getName() { return "POST_INCIDENT_REVIEW"; }
    
    @Override
    public void beginTriage(Object incident) {}
    
    @Override
    public void initiateContainment(Object incident) {}
    
    @Override
    public void beginEradication(Object incident) {}
    
    @Override
    public void beginRecovery(Object incident) {}
    
    @Override
    public void close(Object incident) {}
}

/**
 * PATTERN: State — Concrete State 7: Closed
 */
public class ClosedState implements IncidentState {
    @Override
    public String getName() { return "CLOSED"; }
    
    @Override
    public void beginTriage(Object incident) {}
    
    @Override
    public void initiateContainment(Object incident) {}
    
    @Override
    public void beginEradication(Object incident) {}
    
    @Override
    public void beginRecovery(Object incident) {}
    
    @Override
    public void close(Object incident) {}
}

/**
 * PATTERN: State — Context (manages state transitions)
 */
public class IncidentService {
    // Composition: IncidentService manages state transitions
    private IncidentState currentState = new NewState();
    
    // Dependency: RabbitTemplate for event publishing
    private final org.springframework.amqp.rabbit.core.RabbitTemplate rabbitTemplate;
    
    public IncidentService(org.springframework.amqp.rabbit.core.RabbitTemplate template) {
        this.rabbitTemplate = template;
    }
    
    public void createIncident(DomainEvents.AlertEnrichedEvent event) {}
    
    // Demonstrates State Pattern - changes behavior based on current state
    public void handleIncident(Object incident) {
        currentState.beginTriage(incident);
    }
}


// ============================================================================
// PACKAGE: com.sdapro.services (Response Orchestration Service)
// ============================================================================

/**
 * PATTERN: Strategy — Interface
 * Different severity levels need different response algorithms
 */
public interface ResponseStrategy {
    String getName();
    java.util.List<String> determineActions(String severity, String assetCriticality);
}

/**
 * PATTERN: Strategy — Concrete Strategy 1: Aggressive Containment
 */
public class AggressiveContainmentStrategy implements ResponseStrategy {
    @Override
    public String getName() { return "AGGRESSIVE_CONTAINMENT"; }
    
    @Override
    public java.util.List<String> determineActions(String severity, String assetCriticality) {
        return null;
    }
}

/**
 * PATTERN: Strategy — Concrete Strategy 2: Balanced Response
 */
public class BalancedResponseStrategy implements ResponseStrategy {
    @Override
    public String getName() { return "BALANCED_RESPONSE"; }
    
    @Override
    public java.util.List<String> determineActions(String severity, String assetCriticality) {
        return null;
    }
}

/**
 * PATTERN: Strategy — Concrete Strategy 3: Watch and Wait
 */
public class WatchAndWaitStrategy implements ResponseStrategy {
    @Override
    public String getName() { return "WATCH_AND_WAIT"; }
    
    @Override
    public java.util.List<String> determineActions(String severity, String assetCriticality) {
        return null;
    }
}

/**
 * PATTERN: Decorator — Component Interface
 */
public interface ResponseAction {
    String getType();
    String execute(String target);
    boolean rollback();
}

/**
 * PATTERN: Decorator — Concrete Component
 */
public class BlockIPAction implements ResponseAction {
    @Override
    public String getType() { return "BLOCK_IP"; }
    
    @Override
    public String execute(String target) { return null; }
    
    @Override
    public boolean rollback() { return false; }
}

/**
 * PATTERN: Decorator — Abstract Decorator
 */
public abstract class ResponseActionDecorator implements ResponseAction {
    protected ResponseAction wrappedAction;
    
    public ResponseActionDecorator(ResponseAction action) {
        this.wrappedAction = action;
    }
}

/**
 * PATTERN: Decorator — Concrete Decorator 1: Audit Log
 */
public class AuditLogDecorator extends ResponseActionDecorator {
    public AuditLogDecorator(ResponseAction action) {
        super(action);
    }
    
    @Override
    public String getType() { return "AUDIT_" + wrappedAction.getType(); }
    
    @Override
    public String execute(String target) { return null; }
    
    @Override
    public boolean rollback() { return false; }
}

/**
 * PATTERN: Decorator — Concrete Decorator 2: Approval Gate
 */
public class ApprovalGateDecorator extends ResponseActionDecorator {
    public ApprovalGateDecorator(ResponseAction action) {
        super(action);
    }
    
    @Override
    public String getType() { return "APPROVED_" + wrappedAction.getType(); }
    
    @Override
    public String execute(String target) { return null; }
    
    @Override
    public boolean rollback() { return false; }
}

/**
 * PATTERN: Facade — Simplifies complex pattern interactions
 * Client calls ONE method. Facade hides: strategy selection,
 * action creation, decorator stacking, execution, event publishing
 */
public class IncidentResponseFacade {
    private final AggressiveContainmentStrategy aggressive;
    private final BalancedResponseStrategy balanced;
    private final WatchAndWaitStrategy watchAndWait;

    public IncidentResponseFacade(
        AggressiveContainmentStrategy a,
        BalancedResponseStrategy b,
        WatchAndWaitStrategy w
    ) {
        this.aggressive = a;
        this.balanced = b;
        this.watchAndWait = w;
    }

    // ONE simple call — hides all complexity
    public String assessAndRespond(String incidentId, String severity, String targetIp) {
        ResponseStrategy strategy = selectStrategy(severity);
        java.util.List<String> actions = strategy.determineActions(severity, "HIGH");
        
        ResponseAction action = new BlockIPAction();
        ResponseAction decorated = new ApprovalGateDecorator(new AuditLogDecorator(action));
        return decorated.execute(targetIp);
    }

    private ResponseStrategy selectStrategy(String severity) {
        return switch (severity.toUpperCase()) {
            case "CRITICAL" -> aggressive;
            case "HIGH", "MEDIUM" -> balanced;
            default -> watchAndWait;
        };
    }
}

/**
 * PATTERN: Strategy — Context Service
 */
public class ResponseService {
    // Composition: Service contains multiple strategy implementations
    private final AggressiveContainmentStrategy aggressiveStrategy;
    private final BalancedResponseStrategy balancedStrategy;
    private final WatchAndWaitStrategy watchStrategy;
    
    // Dependency: RabbitTemplate for event publishing
    private final org.springframework.amqp.rabbit.core.RabbitTemplate rabbitTemplate;
    
    public ResponseService(
        AggressiveContainmentStrategy aggressive,
        BalancedResponseStrategy balanced,
        WatchAndWaitStrategy watch,
        org.springframework.amqp.rabbit.core.RabbitTemplate template
    ) {
        this.aggressiveStrategy = aggressive;
        this.balancedStrategy = balanced;
        this.watchStrategy = watch;
        this.rabbitTemplate = template;
    }
    
    private ResponseStrategy selectStrategy(String severity) {
        return switch(severity.toUpperCase()) {
            case "CRITICAL" -> aggressiveStrategy;
            case "HIGH" -> balancedStrategy;
            default -> watchStrategy;
        };
    }
    
    public void executeResponse(DomainEvents.IncidentCreatedEvent event) {}
}


// ============================================================================
// PACKAGE: com.sdapro.services (Audit Service)
// ============================================================================

/**
 * Audit Service - Logs all events for compliance
 */
public class AuditService {
    private final org.springframework.amqp.rabbit.core.RabbitTemplate rabbitTemplate;
    
    public AuditService(org.springframework.amqp.rabbit.core.RabbitTemplate template) {
        this.rabbitTemplate = template;
    }
    
    public void logAuditEvent(String eventType, java.util.Map<String, Object> details) {}
}


// ============================================================================
// PACKAGE: com.sdapro.services (Notification Service)
// ============================================================================

/**
 * Notification Service - Sends notifications to users
 */
public class NotificationService {
    private final org.springframework.amqp.rabbit.core.RabbitTemplate rabbitTemplate;
    
    public NotificationService(org.springframework.amqp.rabbit.core.RabbitTemplate template) {
        this.rabbitTemplate = template;
    }
    
    public void sendNotification(String userId, String message) {}
    
    public void onIncidentCreated(DomainEvents.IncidentCreatedEvent event) {}
}


// ============================================================================
// PACKAGE: com.sdapro.controllers
// ============================================================================

/**
 * REST API Controller for Alert Ingestion
 * Annotation: @RestController, @RequestMapping("/api/alerts")
 */
public class AlertController {
    private final AlertService alertService;
    
    public AlertController(AlertService service) {
        this.alertService = service;
    }
    
    // POST /api/alerts/ingest
    public void ingestAlert(AlertIngestionRequest request) {}
    
    // GET /api/alerts/{id}
    public java.util.Optional<CanonicalAlert> getAlert(java.util.UUID id) {
        return alertService.getAlert(id);
    }
}

/**
 * Alert Ingestion Request DTO
 */
public class AlertIngestionRequest {
    private String sourceType;
    private String severity;
    private String sourceIp;
    private String description;
    
    public AlertIngestionRequest() {}
    public AlertIngestionRequest(String sourceType, String severity, String sourceIp, String description) {
        this.sourceType = sourceType;
        this.severity = severity;
        this.sourceIp = sourceIp;
        this.description = description;
    }
    
    public String getSourceType() { return sourceType; }
    public String getSeverity() { return severity; }
    public String getSourceIp() { return sourceIp; }
    public String getDescription() { return description; }
}

/**
 * REST API Controller for Incident Management
 * Annotation: @RestController, @RequestMapping("/api/incidents")
 */
public class IncidentController {
    // GET /api/incidents
    public java.util.List<String> listIncidents() {
        return new java.util.ArrayList<>();
    }
    
    // GET /api/incidents/{id}
    public String getIncident(java.util.UUID id) {
        return null;
    }
}


// ============================================================================
// PACKAGE: com.sdapro.middleware
// ============================================================================

/**
 * Middleware - Correlation ID Filter for distributed tracing
 */
public class CorrelationIdFilter {
    public void filter(Object request, Object response) {}
}


// ============================================================================
// UML Model Summary - All Relationships Preserved
// ============================================================================

/**
 * CLASS RELATIONSHIPS:
 * 
 * ┌─────────────────────────────────────────────────────────────────────┐
 * │ INHERITANCE RELATIONSHIPS (extends)                                 │
 * ├─────────────────────────────────────────────────────────────────────┤
 * │ - DeduplicationHandler extends EnrichmentHandler                   │
 * │ - GeoIPHandler extends EnrichmentHandler                           │
 * │ - ThreatIntelHandler extends EnrichmentHandler                     │
 * │ - ClassificationHandler extends EnrichmentHandler                  │
 * │ - AuditLogDecorator extends ResponseActionDecorator               │
 * │ - ApprovalGateDecorator extends ResponseActionDecorator           │
 * └─────────────────────────────────────────────────────────────────────┘
 * 
 * ┌─────────────────────────────────────────────────────────────────────┐
 * │ INTERFACE IMPLEMENTATION RELATIONSHIPS (implements)                 │
 * ├─────────────────────────────────────────────────────────────────────┤
 * │ - SplunkNormalizer implements AlertNormalizer                      │
 * │ - CrowdStrikeNormalizer implements AlertNormalizer                │
 * │ - FirewallNormalizer implements AlertNormalizer                    │
 * │ - VirusTotalAdapter implements ThreatIntelProvider                │
 * │ - MISPAdapter implements ThreatIntelProvider                       │
 * │ - NewState implements IncidentState                                │
 * │ - UnderTriageState implements IncidentState                        │
 * │ - ContainmentState implements IncidentState                        │
 * │ - EradicationState implements IncidentState                        │
 * │ - RecoveryState implements IncidentState                           │
 * │ - PostIncidentReviewState implements IncidentState                │
 * │ - ClosedState implements IncidentState                             │
 * │ - AggressiveContainmentStrategy implements ResponseStrategy       │
 * │ - BalancedResponseStrategy implements ResponseStrategy            │
 * │ - WatchAndWaitStrategy implements ResponseStrategy                │
 * │ - BlockIPAction implements ResponseAction                         │
 * │ - ResponseActionDecorator implements ResponseAction               │
 * │ - AuditEventLogger implements EventBusPublisher.EventObserver     │
 * │ - NotificationDispatcher implements EventBusPublisher.EventObserver │
 * │ - DashboardUpdater implements EventBusPublisher.EventObserver    │
 * └─────────────────────────────────────────────────────────────────────┘
 * 
 * ┌─────────────────────────────────────────────────────────────────────┐
 * │ COMPOSITION RELATIONSHIPS (contains-a)                              │
 * ├─────────────────────────────────────────────────────────────────────┤
 * │ - AlertService composes AlertNormalizerFactory                    │
 * │ - AlertService composes SplunkNormalizer                          │
 * │ - AlertService composes CrowdStrikeNormalizer                     │
 * │ - AlertService composes FirewallNormalizer                        │
 * │ - AlertService composes AlertRepository                          │
 * │ - EnrichmentService composes EnrichmentPipeline                   │
 * │ - EnrichmentService composes DeduplicationHandler                 │
 * │ - EnrichmentService composes GeoIPHandler                         │
 * │ - EnrichmentService composes ThreatIntelHandler                   │
 * │ - EnrichmentService composes ClassificationHandler                │
 * │ - EnrichmentPipeline composes DeduplicationHandler                │
 * │ - EnrichmentPipeline composes GeoIPHandler                        │
 * │ - EnrichmentPipeline composes ThreatIntelHandler                  │
 * │ - EnrichmentPipeline composes ClassificationHandler               │
 * │ - ThreatIntelService composes VirusTotalAdapter                   │
 * │ - ThreatIntelService composes MISPAdapter                         │
 * │ - ThreatIntelService composes CachingProxy                        │
 * │ - IncidentService composes IncidentState (state: NewState)        │
 * │ - ResponseService composes AggressiveContainmentStrategy          │
 * │ - ResponseService composes BalancedResponseStrategy               │
 * │ - ResponseService composes WatchAndWaitStrategy                   │
 * │ - IncidentResponseFacade composes AggressiveContainmentStrategy  │
 * │ - IncidentResponseFacade composes BalancedResponseStrategy       │
 * │ - IncidentResponseFacade composes WatchAndWaitStrategy           │
 * │ - ResponseActionDecorator composes ResponseAction                │
 * │ - AlertController composes AlertService                          │
 * │ - IncidentController composes IncidentService                    │
 * │ - AuditService composes RabbitTemplate                           │
 * │ - NotificationService composes RabbitTemplate                    │
 * └─────────────────────────────────────────────────────────────────────┘
 * 
 * ┌─────────────────────────────────────────────────────────────────────┐
 * │ DEPENDENCY INJECTION RELATIONSHIPS                                  │
 * ├─────────────────────────────────────────────────────────────────────┤
 * │ - AlertService depends on RabbitTemplate                          │
 * │ - EnrichmentService depends on RabbitTemplate                     │
 * │ - ThreatIntelService depends on RabbitTemplate                    │
 * │ - IncidentService depends on RabbitTemplate                       │
 * │ - ResponseService depends on RabbitTemplate                       │
 * │ - AuditService depends on RabbitTemplate                          │
 * │ - NotificationService depends on RabbitTemplate                   │
 * └─────────────────────────────────────────────────────────────────────┘
 * 
 * ┌─────────────────────────────────────────────────────────────────────┐
 * │ USES RELATIONSHIPS (Uses-a)                                        │
 * ├─────────────────────────────────────────────────────────────────────┤
 * │ - AlertService uses AlertNormalizer (through factory)             │
 * │ - EnrichmentHandler chain uses AlertContext data structure       │
 * │ - EnrichmentPipeline uses EnrichmentHandler interface            │
 * │ - ThreatIntelService uses ThreatIntelProvider interface          │
 * │ - ThreatIntelService uses CachingProxy                           │
 * │ - IncidentService uses IncidentState interface                   │
 * │ - ResponseService uses ResponseStrategy interface                │
 * │ - IncidentResponseFacade uses ResponseStrategy interface        │
 * │ - IncidentResponseFacade uses ResponseAction interface          │
 * │ - EventBusPublisher uses EventObserver interface                 │
 * │ - All services use DomainEvents classes                         │
 * │ - AlertService uses CanonicalAlert DTO                          │
 * └─────────────────────────────────────────────────────────────────────┘
 */

