package com.sdapro.services.pipeline;

import org.springframework.stereotype.Service;

// PATTERN: Chain of Responsibility — Pipeline Assembler
// RATIONALE: Assembles the chain in correct order.
// To reorder or add a handler, change ONLY this class.

@Service
public class EnrichmentPipeline {

    private final DeduplicationHandler dedup;
    private final GeoIPHandler geoIP;
    private final ThreatIntelHandler threatIntel;
    private final ClassificationHandler classification;

    public EnrichmentPipeline(DeduplicationHandler dedup, GeoIPHandler geoIP,
                               ThreatIntelHandler threatIntel, ClassificationHandler classification) {
        this.dedup          = dedup;
        this.geoIP          = geoIP;
        this.threatIntel    = threatIntel;
        this.classification = classification;

        // Wire the chain: dedup → geoIP → threatIntel → classification
        dedup.setNext(geoIP).setNext(threatIntel).setNext(classification);
        System.out.println("[PATTERN: Chain of Responsibility] Pipeline assembled: Dedup→GeoIP→ThreatIntel→Classification");
    }

    public EnrichmentHandler.AlertContext process(String alertId, String sourceIp, String severity) {
        System.out.println("\n[PATTERN: Chain of Responsibility] Starting enrichment pipeline for: " + alertId);
        EnrichmentHandler.AlertContext ctx = new EnrichmentHandler.AlertContext(alertId, sourceIp, severity);
        dedup.handle(ctx);   // kicks off the whole chain
        return ctx;
    }
}
