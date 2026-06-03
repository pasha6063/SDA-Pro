package com.sdapro.services.pipeline;

import org.springframework.stereotype.Component;

// PATTERN: Chain of Responsibility — Handler 2 (GeoIP Enrichment)
// RATIONALE: Adds geographic location to the alert based on source IP.
// Completely independent of deduplication — just does its job and passes on.

@Component
public class GeoIPHandler extends EnrichmentHandler {

    @Override
    protected void doHandle(AlertContext alert) {
        System.out.println("[PATTERN: Chain of Responsibility] Handler 2: GeoIPHandler");
        // Mock GeoIP lookup (real impl would call MaxMind or ip-api.com)
        alert.geoLocation = mockGeoLookup(alert.sourceIp);
        System.out.println("  → GeoIP enriched: " + alert.sourceIp + " → " + alert.geoLocation);
    }

    private String mockGeoLookup(String ip) {
        if (ip == null || ip.startsWith("192.168") || ip.startsWith("10.")) return "Internal Network";
        if (ip.startsWith("8.8"))  return "United States (Google)";
        if (ip.startsWith("1.1"))  return "Australia (Cloudflare)";
        return "Unknown Location [" + ip + "]";
    }
}
