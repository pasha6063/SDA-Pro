package com.sdapro.services.decorator;
// PATTERN: Decorator — Abstract Decorator
// Wraps any ResponseAction and delegates to it, subclasses add behavior
public abstract class ResponseActionDecorator implements ResponseAction {
    protected final ResponseAction wrapped;
    public ResponseActionDecorator(ResponseAction wrapped) { this.wrapped = wrapped; }
    @Override public String getType()            { return wrapped.getType(); }
    @Override public String execute(String t)    { return wrapped.execute(t); }
    @Override public boolean rollback()          { return wrapped.rollback(); }
}
