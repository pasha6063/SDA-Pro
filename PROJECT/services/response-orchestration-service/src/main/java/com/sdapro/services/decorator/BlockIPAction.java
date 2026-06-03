package com.sdapro.services.decorator;
// PATTERN: Decorator — Concrete Component (real action being decorated)
public class BlockIPAction implements ResponseAction {
    @Override public String getType() { return "BLOCK_IP"; }
    @Override public String execute(String target) {
        System.out.println("[Decorator base] BlockIPAction executing for: " + target);
        return "SUCCESS";
    }
    @Override public boolean rollback() {
        System.out.println("[Decorator base] BlockIPAction rolling back");
        return true;
    }
}
