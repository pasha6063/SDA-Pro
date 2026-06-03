package com.sdapro.domain.state;
// PATTERN: State — Concrete State (UnderTriage)
// RATIONALE: Analyst is investigating. Only legal action = initiate containment.
public class UnderTriageState implements IncidentState {
    @Override public String getName() { return "UNDER_TRIAGE"; }
    @Override public void beginTriage(Object i)          { throw new IllegalStateException("Already in triage"); }
    @Override public void initiateContainment(Object i)  { System.out.println("[PATTERN: State] UNDER_TRIAGE → CONTAINMENT"); }
    @Override public void beginEradication(Object i)     { throw new IllegalStateException("Cannot eradicate from TRIAGE state"); }
    @Override public void beginRecovery(Object i)        { throw new IllegalStateException("Cannot recover from TRIAGE state"); }
    @Override public void close(Object i)                { throw new IllegalStateException("Cannot close from TRIAGE state"); }
}
