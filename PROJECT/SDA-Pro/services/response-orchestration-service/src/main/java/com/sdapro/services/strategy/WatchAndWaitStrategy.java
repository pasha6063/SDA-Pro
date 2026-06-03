package com.sdapro.services.strategy;
import org.springframework.stereotype.Component;
import java.util.List;
// PATTERN: Strategy — WatchAndWait (for LOW incidents)
@Component
public class WatchAndWaitStrategy implements ResponseStrategy {
    @Override public String getName() { return "WATCH_AND_WAIT"; }
    @Override public List<String> determineActions(String severity, String assetCriticality) {
        System.out.println("[PATTERN: Strategy] WatchAndWaitStrategy selected for: " + severity);
        return List.of("LOG_ALERT", "MONITOR_TRAFFIC");
    }
}
