package com.sdapro.controllers;

public class AlertIngestionRequest {
    private final String sourceType;
    private final String severity;
    private final String sourceIp;
    private final String destinationIp;
    private final String description;

    public AlertIngestionRequest(String sourceType, String severity, String sourceIp, String destinationIp, String description) {
        this.sourceType = sourceType;
        this.severity = severity;
        this.sourceIp = sourceIp;
        this.destinationIp = destinationIp;
        this.description = description;
    }

    public String sourceType() { return sourceType; }
    public String severity() { return severity; }
    public String sourceIp() { return sourceIp; }
    public String destinationIp() { return destinationIp; }
    public String description() { return description; }
}
