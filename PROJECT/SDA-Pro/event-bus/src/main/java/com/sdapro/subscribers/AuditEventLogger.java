package com.sdapro.subscribers;

import com.sdapro.publisher.EventBusPublisher.EventObserver;
import java.util.Map;

// PATTERN: Observer — Concrete Observer (Audit Logger)
// RATIONALE: EVERY event must be immutably logged for compliance (SOC2, GDPR).
// AuditLogger observes all events and writes to audit table automatically.

public class AuditEventLogger implements EventObserver {

    @Override
    public String getObserverId() { return "AuditEventLogger"; }

    @Override
    public void update(String eventType, Map<String, Object> data) {
        System.out.println("[PATTERN: Observer] AuditEventLogger.update() → writing audit trail for: " + eventType);
        // Real impl: INSERT INTO audit_logs(event_type, details, created_at) ...
    }
}
