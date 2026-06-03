package com.sdapro.domain.state;

// PATTERN: State — Interface
// RATIONALE: An incident behaves DIFFERENTLY depending on its current state.
// In NewState you can only start triage. In ContainmentState you can block IPs.
// Instead of giant if/else chains, each state is its own class with its own rules.

public interface IncidentState {
    String getName();
    void beginTriage(Object incident);
    void initiateContainment(Object incident);
    void beginEradication(Object incident);
    void beginRecovery(Object incident);
    void close(Object incident);
}
