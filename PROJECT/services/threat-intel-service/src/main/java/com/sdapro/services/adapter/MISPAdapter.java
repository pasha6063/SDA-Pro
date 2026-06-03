package com.sdapro.services.adapter;
import org.springframework.stereotype.Component;
// PATTERN: Adapter — MISP
// RATIONALE: MISP uses /attributes/restSearch. Completely different from VT. Adapter handles translation.
@Component
public class MISPAdapter implements ThreatIntelProvider {
    @Override
    public String checkReputation(String indicator, String type) {
        System.out.println("[PATTERN: Adapter] MISPAdapter translating to MISP API format");
        return "UNKNOWN";  // mock
    }
}
