package com.sdapro.domain.state;
// PATTERN: State — Concrete State (Eradication)
// RATIONALE: Removing malware/attacker from systems.
public class EradicationState implements IncidentState {
    @Override public String getName() { return "ERADICATION"; }
    @Override public void beginTriage(Object i)          { throw new IllegalStateException("Cannot triage during eradication"); }
    @Override public void initiateContainment(Object i)  { throw new IllegalStateException("Already past containment"); }
    @Override public void beginEradication(Object i)     { throw new IllegalStateException("Already in eradication"); }
    @Override public void beginRecovery(Object i)        { System.out.println("[PATTERN: State] ERADICATION → RECOVERY"); }
    @Override public void close(Object i)                { throw new IllegalStateException("Cannot close during eradication"); }
}
