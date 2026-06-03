package com.sdapro.domain.state;
// PATTERN: State — Concrete State (Containment)
// RATIONALE: Threat is being contained (blocking IPs, isolating endpoints).
public class ContainmentState implements IncidentState {
    @Override public String getName() { return "CONTAINMENT"; }
    @Override public void beginTriage(Object i)          { throw new IllegalStateException("Cannot re-triage during containment"); }
    @Override public void initiateContainment(Object i)  { throw new IllegalStateException("Already in containment"); }
    @Override public void beginEradication(Object i)     { System.out.println("[PATTERN: State] CONTAINMENT → ERADICATION"); }
    @Override public void beginRecovery(Object i)        { throw new IllegalStateException("Cannot recover before eradication"); }
    @Override public void close(Object i)                { throw new IllegalStateException("Cannot close during containment"); }
}
