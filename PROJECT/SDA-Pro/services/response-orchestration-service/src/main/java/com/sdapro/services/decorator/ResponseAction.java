package com.sdapro.services.decorator;
// PATTERN: Decorator — Component Interface
public interface ResponseAction {
    String getType();
    String execute(String target);
    boolean rollback();
}
