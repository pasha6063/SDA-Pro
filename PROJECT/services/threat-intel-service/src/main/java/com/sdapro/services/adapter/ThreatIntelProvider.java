package com.sdapro.services.adapter;
// PATTERN: Adapter — Target Interface
public interface ThreatIntelProvider {
    String checkReputation(String indicator, String type);
}
