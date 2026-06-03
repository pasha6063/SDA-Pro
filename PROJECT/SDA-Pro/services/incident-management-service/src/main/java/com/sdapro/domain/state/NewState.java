package com.sdapro.domain.state;
// PATTERN: State — Concrete State (New)
// RATIONALE: Fresh incident. Only legal action = begin triage. Everything else blocked.
public class NewState implements IncidentState {
    @Override public String getName() { return "NEW"; }
    @Override public void beginTriage(Object i)          { System.out.println("[PATTERN: State] NEW → UNDER_TRIAGE"); }
    @Override public void initiateContainment(Object i)  { throw new IllegalStateException("Cannot contain from NEW state"); }
    @Override public void beginEradication(Object i)     { throw new IllegalStateException("Cannot eradicate from NEW state"); }
    @Override public void beginRecovery(Object i)        { throw new IllegalStateException("Cannot recover from NEW state"); }
    @Override public void close(Object i)                { throw new IllegalStateException("Cannot close from NEW state"); }
}
