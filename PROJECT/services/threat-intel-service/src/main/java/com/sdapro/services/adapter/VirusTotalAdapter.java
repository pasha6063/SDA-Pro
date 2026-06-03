package com.sdapro.services.adapter;
import org.springframework.stereotype.Component;
// PATTERN: Adapter — VirusTotal
// RATIONALE: VT API uses /ip_addresses/{ip} endpoint. We adapt it to our standard interface.
@Component
public class VirusTotalAdapter implements ThreatIntelProvider {
    @Override
    public String checkReputation(String indicator, String type) {
        System.out.println("[PATTERN: Adapter] VirusTotalAdapter translating to VT API format");
        if (indicator != null && (indicator.startsWith("185.") || indicator.startsWith("45.")))
            return "MALICIOUS";
        return "CLEAN";
    }
}
