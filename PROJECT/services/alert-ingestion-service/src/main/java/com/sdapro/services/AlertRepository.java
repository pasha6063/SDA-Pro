package com.sdapro.services;

import com.sdapro.shared.contracts.CanonicalAlert;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class AlertRepository {
    private final Map<UUID, CanonicalAlert> alerts = new HashMap<>();
    
    public void save(CanonicalAlert alert) {
        alerts.put(alert.id(), alert);
    }
    
    public Optional<CanonicalAlert> findById(UUID id) {
        return Optional.ofNullable(alerts.get(id));
    }
}
