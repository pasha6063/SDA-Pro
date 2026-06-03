package com.sdapro.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
public class IncidentController {
    
    @GetMapping
    public ResponseEntity<String> listIncidents() {
        return ResponseEntity.ok("{\"incidents\": []}");
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<String> getIncident(@PathVariable UUID id) {
        return ResponseEntity.ok("{\"id\": \"" + id + "\"}");
    }
}
