package com.sdapro.domain.state;
// PATTERN: State — Concrete State (Recovery)
// RATIONALE: Systems being restored. Can move to close.
public class RecoveryState implements IncidentState {
    @Override public String getName() { return "RECOVERY"; }
    @Override public void beginTriage(Object i)          { throw new IllegalStateException("Cannot triage during recovery"); }
    @Override public void initiateContainment(Object i)  { throw new IllegalStateException("Already past containment"); }
    @Override public void beginEradication(Object i)     { throw new IllegalStateException("Already past eradication"); }
    @Override public void beginRecovery(Object i)        { throw new IllegalStateException("Already in recovery"); }
    @Override public void close(Object i)                { System.out.println("[PATTERN: State] RECOVERY → CLOSED"); }
}
