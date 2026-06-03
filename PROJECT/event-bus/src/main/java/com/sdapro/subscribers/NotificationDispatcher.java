package com.sdapro.subscribers;

import com.sdapro.publisher.EventBusPublisher.EventObserver;
import java.util.Map;

// PATTERN: Observer — Concrete Observer (Notification)
// RATIONALE: CRITICAL incidents trigger PagerDuty/Slack alerts automatically.
// Dispatcher observes incident events and decides if notification is needed.

public class NotificationDispatcher implements EventObserver {

    @Override
    public String getObserverId() { return "NotificationDispatcher"; }

    @Override
    public void update(String eventType, Map<String, Object> data) {
        System.out.println("[PATTERN: Observer] NotificationDispatcher.update() → evaluating notification for: " + eventType);
        String severity = (String) data.getOrDefault("severity", "LOW");
        if ("CRITICAL".equals(severity) || "HIGH".equals(severity)) {
            System.out.println("  → Sending PagerDuty alert for " + severity + " incident!");
        }
    }
}
