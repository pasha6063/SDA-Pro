package com.sdapro.services.strategy;
import org.springframework.stereotype.Component;
import java.util.List;
// PATTERN: Strategy — Aggressive (for CRITICAL incidents)
@Component
public class AggressiveContainmentStrategy implements ResponseStrategy {
    @Override public String getName() { return "AGGRESSIVE_CONTAINMENT"; }
    @Override public List<String> determineActions(String severity, String assetCriticality) {
        System.out.println("[PATTERN: Strategy] AggressiveContainmentStrategy selected for: " + severity);
        return List.of("ISOLATE_ENDPOINT", "BLOCK_IP", "DISABLE_USER", "ESCALATE_TIER3");
    }
}
