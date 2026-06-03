-- SDA-Pro Database Schema

CREATE TABLE IF NOT EXISTS alerts (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    source_type VARCHAR(50) NOT NULL,
    severity VARCHAR(20) NOT NULL,
    raw_payload JSONB,
    normalized_data JSONB,
    created_at TIMESTAMP DEFAULT NOW(),
    enriched_at TIMESTAMP,
    campaign_id UUID
);

CREATE TABLE IF NOT EXISTS incidents (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    title VARCHAR(255) NOT NULL,
    current_state VARCHAR(50) NOT NULL DEFAULT 'NEW',
    severity VARCHAR(20) NOT NULL,
    assigned_analyst_id UUID,
    correlation_rule VARCHAR(100),
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS response_actions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    incident_id UUID REFERENCES incidents(id),
    action_type VARCHAR(50) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    target VARCHAR(255),
    outcome JSONB,
    executed_at TIMESTAMP,
    executed_by VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS audit_logs (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    event_type VARCHAR(100) NOT NULL,
    entity_id UUID,
    entity_type VARCHAR(50),
    details JSONB,
    actor VARCHAR(100),
    created_at TIMESTAMP DEFAULT NOW()
);

CREATE INDEX idx_alerts_source ON alerts(source_type);
CREATE INDEX idx_alerts_severity ON alerts(severity);
CREATE INDEX idx_incidents_state ON incidents(current_state);
CREATE INDEX idx_audit_event_type ON audit_logs(event_type);
CREATE INDEX idx_audit_created ON audit_logs(created_at);
