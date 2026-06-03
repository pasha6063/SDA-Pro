package com.sdapro.controllers;

import com.sdapro.shared.contracts.CanonicalAlert;
import com.sdapro.services.AlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/alerts")
@RequiredArgsConstructor
public class AlertController {
    
    private final AlertService alertService;
    
    @PostMapping("/ingest")
    public ResponseEntity<UUID> ingestAlert(@RequestBody AlertIngestionRequest request) {
        UUID alertId = alertService.ingestAlert(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(alertId);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CanonicalAlert> getAlert(@PathVariable UUID id) {
        return alertService.getAlert(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
