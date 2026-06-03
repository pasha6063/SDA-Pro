package com.sdapro.services.pipeline;

import org.springframework.stereotype.Component;

// PATTERN: Chain of Responsibility — Handler 3 (Threat Intel)
// RATIONALE: Checks IP reputation against threat intelligence feeds.
// Uses the Proxy pattern internally to cache results (see ThreatIntelProxy).

@Component
public class ThreatIntelHandler extends EnrichmentHandler {

    @Override
    protected void doHandle(AlertContext alert) {
        System.out.println("[PATTERN: Chain of Responsibility] Handler 3: ThreatIntelHandler");
        // Mock threat intel lookup (real impl calls ThreatIntelService via Proxy)
        alert.reputationScore = mockReputationLookup(alert.sourceIp);
        System.out.println("  → Reputation score: " + alert.sourceIp + " → " + alert.reputationScore);

        // Upgrade severity if IP is known malicious
        if ("MALICIOUS".equals(alert.reputationScore) && !"CRITICAL".equals(alert.severity)) {
            alert.severity = "HIGH";
            System.out.println("  → Severity upgraded to HIGH due to malicious IP");
        }
    }

    private String mockReputationLookup(String ip) {
        if (ip != null && (ip.startsWith("185.") || ip.startsWith("45."))) return "MALICIOUS";
        if (ip != null && ip.startsWith("192.168")) return "INTERNAL";
        return "CLEAN";
    }
}
