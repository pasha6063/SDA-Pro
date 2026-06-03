package com.sdapro.services.proxy;

import com.sdapro.services.adapter.ThreatIntelProvider;
import com.sdapro.services.adapter.VirusTotalAdapter;
import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;

// PATTERN: Proxy — Caching Proxy
// RATIONALE: VT free tier = 4 req/min. Cache avoids rate limiting.
// Proxy wraps real provider — caller doesn't know if result came from cache or API.

@Component
public class CachingProxy implements ThreatIntelProvider {

    private final ThreatIntelProvider realProvider;
    private final Map<String, String> cache = new HashMap<>();

    public CachingProxy(VirusTotalAdapter realProvider) {
        this.realProvider = realProvider;
    }

    @Override
    public String checkReputation(String indicator, String type) {
        System.out.println("[PATTERN: Proxy] CachingProxy.checkReputation() for: " + indicator);
        if (cache.containsKey(indicator)) {
            System.out.println("[PATTERN: Proxy] CACHE HIT — skipping API call");
            return cache.get(indicator);
        }
        System.out.println("[PATTERN: Proxy] CACHE MISS — calling real provider");
        String result = realProvider.checkReputation(indicator, type);
        cache.put(indicator, result);
        return result;
    }
}
