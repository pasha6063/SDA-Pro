package com.sdapro.domain.state;
// PATTERN: State — Concrete State (PostIncidentReview)
// RATIONALE: Writing the post-mortem report. Can then close.
public class PostIncidentReviewState implements IncidentState {
    @Override public String getName() { return "POST_INCIDENT_REVIEW"; }
    @Override public void beginTriage(Object i)          { throw new IllegalStateException("Incident already resolved"); }
    @Override public void initiateContainment(Object i)  { throw new IllegalStateException("Incident already resolved"); }
    @Override public void beginEradication(Object i)     { throw new IllegalStateException("Incident already resolved"); }
    @Override public void beginRecovery(Object i)        { throw new IllegalStateException("Incident already resolved"); }
    @Override public void close(Object i)                { System.out.println("[PATTERN: State] POST_INCIDENT_REVIEW → CLOSED"); }
}
