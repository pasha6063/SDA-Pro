package com.sdapro.services.decorator;
// PATTERN: Decorator — Adds audit logging before/after execution
public class AuditLogDecorator extends ResponseActionDecorator {
    public AuditLogDecorator(ResponseAction action) { super(action); }
    @Override
    public String execute(String target) {
        System.out.println("[PATTERN: Decorator] AuditLogDecorator PRE-log for: " + getType());
        String result = wrapped.execute(target);
        System.out.println("[PATTERN: Decorator] AuditLogDecorator POST-log. Result: " + result);
        return result;
    }
}
