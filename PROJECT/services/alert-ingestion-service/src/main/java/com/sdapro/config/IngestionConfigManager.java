package com.sdapro.config;

import java.util.HashMap;
import java.util.Map;

// PATTERN: Singleton
// RATIONALE: Only ONE config manager should exist for the ingestion service.
// Multiple instances could cause inconsistent config. Singleton = single source of truth.

public class IngestionConfigManager {

    private static IngestionConfigManager instance;  // the ONE object

    private final Map<String, Boolean> enabledSources = new HashMap<>();
    private final Map<String, String>  sourceEndpoints = new HashMap<>();

    private IngestionConfigManager() {               // private = nobody can do "new"
        enabledSources.put("SPLUNK",       true);
        enabledSources.put("CROWDSTRIKE",  true);
        enabledSources.put("FIREWALL",     true);
        sourceEndpoints.put("SPLUNK",      "/ingest/splunk");
        sourceEndpoints.put("CROWDSTRIKE", "/ingest/crowdstrike");
        sourceEndpoints.put("FIREWALL",    "/ingest/firewall");
    }

    public static synchronized IngestionConfigManager getInstance() { // ONLY entry point
        if (instance == null) {
            instance = new IngestionConfigManager();
            System.out.println("[PATTERN: Singleton] IngestionConfigManager instance created");
        }
        return instance;
    }

    public boolean isSourceEnabled(String sourceType) {
        return enabledSources.getOrDefault(sourceType, false);
    }

    public String getEndpoint(String sourceType) {
        return sourceEndpoints.getOrDefault(sourceType, "/ingest/unknown");
    }
}
