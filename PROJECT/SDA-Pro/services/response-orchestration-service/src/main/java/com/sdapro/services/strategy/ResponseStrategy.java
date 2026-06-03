package com.sdapro.services.strategy;
import java.util.List;
// PATTERN: Strategy — Interface
// RATIONALE: Different severity levels need different response algorithms.
// Swap strategies at runtime without changing the caller.
public interface ResponseStrategy {
    String getName();
    List<String> determineActions(String severity, String assetCriticality);
}
