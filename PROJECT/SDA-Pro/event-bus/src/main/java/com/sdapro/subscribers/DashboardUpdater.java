package com.sdapro.subscribers;

import com.sdapro.publisher.EventBusPublisher.EventObserver;
import java.util.Map;

// PATTERN: Observer — Concrete Observer (Dashboard)
// RATIONALE: When any incident event fires, dashboard must refresh.
// Dashboard doesn't poll — it gets PUSHED updates automatically.

public class DashboardUpdater implements EventObserver {

    @Override
    public String getObserverId() { return "DashboardUpdater"; }

    @Override
    public void update(String eventType, Map<String, Object> data) {
        System.out.println("[PATTERN: Observer] DashboardUpdater.update() → pushing to WebSocket: " + eventType);
        // Real impl: sends SSE/WebSocket push to connected browser clients
    }
}
