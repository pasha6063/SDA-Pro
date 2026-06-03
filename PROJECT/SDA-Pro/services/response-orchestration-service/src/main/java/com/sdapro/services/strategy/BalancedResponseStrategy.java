package com.sdapro.services.strategy;
import org.springframework.stereotype.Component;
import java.util.List;
// PATTERN: Strategy — Balanced (for HIGH/MEDIUM incidents)
@Component
public class BalancedResponseStrategy implements ResponseStrategy {
    @Override public String getName() { return "BALANCED"; }
    @Override public List<String> determineActions(String severity, String assetCriticality) {
        System.out.println("[PATTERN: Strategy] BalancedResponseStrategy selected for: " + severity);
        return List.of("BLOCK_IP", "QUARANTINE_FILE", "NOTIFY_ANALYST");
    }
}
