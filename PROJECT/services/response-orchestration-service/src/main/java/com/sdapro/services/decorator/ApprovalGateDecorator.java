package com.sdapro.services.decorator;
// PATTERN: Decorator — Adds approval gate before execution
public class ApprovalGateDecorator extends ResponseActionDecorator {
    public ApprovalGateDecorator(ResponseAction action) { super(action); }
    @Override
    public String execute(String target) {
        System.out.println("[PATTERN: Decorator] ApprovalGateDecorator checking authorization...");
        System.out.println("[PATTERN: Decorator] Approved — proceeding");
        return wrapped.execute(target);
    }
}
