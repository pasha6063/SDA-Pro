package com.sdapro.domain.state;
// PATTERN: State — Concrete State (Closed)
// RATIONALE: Terminal state. No further transitions allowed.
public class ClosedState implements IncidentState {
    @Override public String getName() { return "CLOSED"; }
    @Override public void beginTriage(Object i)          { throw new IllegalStateException("Incident is closed"); }
    @Override public void initiateContainment(Object i)  { throw new IllegalStateException("Incident is closed"); }
    @Override public void beginEradication(Object i)     { throw new IllegalStateException("Incident is closed"); }
    @Override public void beginRecovery(Object i)        { throw new IllegalStateException("Incident is closed"); }
    @Override public void close(Object i)                { throw new IllegalStateException("Already closed"); }
}
