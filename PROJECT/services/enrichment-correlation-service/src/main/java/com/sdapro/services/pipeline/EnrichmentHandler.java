package com.sdapro.services.pipeline;

// PATTERN: Chain of Responsibility — Abstract Handler
// RATIONALE: Each enrichment step (dedup, geoIP, threat intel, classification)
// is independent. Chain them in any order. Add/remove steps without touching others.

public abstract class EnrichmentHandler {

    private EnrichmentHandler nextHandler;   // pointer to next in chain

    // Connect handlers: handler1.setNext(handler2).setNext(handler3)
    public EnrichmentHandler setNext(EnrichmentHandler next) {
        this.nextHandler = next;
        return next;                         // returns next so you can chain .setNext()
    }

    // Template method: do MY work, then pass to next handler
    public void handle(AlertContext alert) {
        doHandle(alert);                     // my specific work
        if (nextHandler != null) {
            nextHandler.handle(alert);       // pass to next in chain
        }
    }

    // Each subclass implements this — their specific enrichment logic
    protected abstract void doHandle(AlertContext alert);

    // Simple data bag passed through the chain
    public static class AlertContext {
        public String alertId;
        public String sourceIp;
        public String severity;
        public String geoLocation    = "Unknown";
        public String reputationScore = "Unknown";
        public String assetOwner     = "Unknown";
        public boolean isDuplicate   = false;

        public AlertContext(String alertId, String sourceIp, String severity) {
            this.alertId  = alertId;
            this.sourceIp = sourceIp;
            this.severity = severity;
        }
    }
}
