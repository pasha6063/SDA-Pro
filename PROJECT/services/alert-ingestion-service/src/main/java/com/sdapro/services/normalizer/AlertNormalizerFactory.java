package com.sdapro.services.normalizer;

import org.springframework.stereotype.Component;
import java.util.List;

// PATTERN: Factory Method — Creator (Factory)
// RATIONALE: Caller only says createNormalizer("SPLUNK"). Factory picks the right class.
// To add a new source later: add one new class. Zero changes to existing code.

@Component
public class AlertNormalizerFactory {

    private final List<AlertNormalizer> normalizers;

    public AlertNormalizerFactory(List<AlertNormalizer> normalizers) {
        this.normalizers = normalizers;
        System.out.println("[PATTERN: Factory Method] Factory ready with " + normalizers.size() + " normalizers");
    }

    public AlertNormalizer createNormalizer(String sourceType) {
        System.out.println("[PATTERN: Factory Method] createNormalizer called for: " + sourceType);
        return normalizers.stream()
            .filter(n -> n.supports(sourceType))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("No normalizer for: " + sourceType));
    }
}
