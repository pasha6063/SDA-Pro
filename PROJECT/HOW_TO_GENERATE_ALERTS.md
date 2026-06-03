# 🚨 How to Generate & Send Alerts in SDA-Pro

## Overview
The SDA-Pro Alert Ingestion Service accepts security alerts from various sources and processes them through the event-driven pipeline.

---

## 📡 Method 1: Using cURL (Terminal)

### Simple Alert Generation

```bash
curl -X POST http://localhost:8081/api/alerts/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "sourceType": "SPLUNK",
    "severity": "HIGH",
    "sourceIp": "192.168.1.100",
    "destinationIp": "10.0.0.1",
    "description": "Suspicious login attempt detected"
  }'
```

### Response
```json
{
  "alertId": "550e8400-e29b-41d4-a716-446655440000",
  "timestamp": "2026-05-23T14:30:00Z",
  "status": "INGESTED"
}
```

---

## 📋 Alert Data Format

### Required Fields
```json
{
  "sourceType": "SPLUNK|CROWDSTRIKE|FIREWALL|CLOUD_SIEM|THREAT_FEED",
  "severity": "LOW|MEDIUM|HIGH|CRITICAL",
  "sourceIp": "string (IPv4 address)",
  "destinationIp": "string (IPv4 address)",
  "description": "string (alert description)"
}
```

---

## 🧪 Test Examples

### Example 1: Critical Firewall Alert
```bash
curl -X POST http://localhost:8081/api/alerts/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "sourceType": "FIREWALL",
    "severity": "CRITICAL",
    "sourceIp": "203.0.113.45",
    "destinationIp": "10.0.1.50",
    "description": "DDoS attack detected - 10000 packets/sec from external IP"
  }'
```

### Example 2: Medium Priority SIEM Alert
```bash
curl -X POST http://localhost:8081/api/alerts/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "sourceType": "CLOUD_SIEM",
    "severity": "MEDIUM",
    "sourceIp": "10.0.2.100",
    "destinationIp": "10.0.3.200",
    "description": "Unusual data access pattern detected - employee accessing 500+ files in 5 minutes"
  }'
```

### Example 3: Threat Feed Alert
```bash
curl -X POST http://localhost:8081/api/alerts/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "sourceType": "THREAT_FEED",
    "severity": "HIGH",
    "sourceIp": "198.51.100.25",
    "destinationIp": "10.0.4.75",
    "description": "IP address matched known malicious C&C server - Trojan activity suspected"
  }'
```

### Example 4: Credential Attack
```bash
curl -X POST http://localhost:8081/api/alerts/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "sourceType": "SPLUNK",
    "severity": "CRITICAL",
    "sourceIp": "192.168.100.50",
    "destinationIp": "10.0.5.100",
    "description": "Failed login attempts from admin account - 50 attempts in 2 minutes - possible credential brute force attack"
  }'
```

### Example 5: Low Priority Alert
```bash
curl -X POST http://localhost:8081/api/alerts/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "sourceType": "SPLUNK",
    "severity": "LOW",
    "sourceIp": "10.0.6.10",
    "destinationIp": "10.0.7.20",
    "description": "Failed SSH login attempt - account does not exist"
  }'
```

---

## 🐍 Method 2: Using Python Script

### Save as `send_alert.py`

```python
import requests
import json
from datetime import datetime

def send_alert(source_type, severity, source_ip, dest_ip, description):
    """Send an alert to SDA-Pro Alert Ingestion Service"""
    
    url = "http://localhost:8081/api/alerts/ingest"
    
    payload = {
        "sourceType": source_type,
        "severity": severity,
        "sourceIp": source_ip,
        "destinationIp": dest_ip,
        "description": description
    }
    
    headers = {
        "Content-Type": "application/json"
    }
    
    try:
        response = requests.post(url, json=payload, headers=headers, timeout=5)
        response.raise_for_status()
        
        result = response.json()
        print(f"✓ Alert sent successfully!")
        print(f"  Alert ID: {result.get('alertId')}")
        print(f"  Status: {result.get('status')}")
        
        return result
        
    except requests.exceptions.ConnectionError:
        print("✗ Error: Cannot connect to Alert Service on port 8081")
        print("  Make sure the service is running")
    except Exception as e:
        print(f"✗ Error: {str(e)}")

# Example usage
if __name__ == "__main__":
    
    # Test 1: DDoS Alert
    print("Sending DDoS Alert...")
    send_alert(
        source_type="FIREWALL",
        severity="CRITICAL",
        source_ip="203.0.113.45",
        dest_ip="10.0.1.50",
        description="DDoS attack detected - 10000 packets/sec"
    )
    
    print("\nSending Data Exfiltration Alert...")
    send_alert(
        source_type="CLOUD_SIEM",
        severity="HIGH",
        source_ip="10.0.2.100",
        dest_ip="10.0.3.200",
        description="Unusual data transfer to external IP detected"
    )
    
    print("\nSending Threat Feed Alert...")
    send_alert(
        source_type="THREAT_FEED",
        severity="HIGH",
        source_ip="198.51.100.25",
        dest_ip="10.0.4.75",
        description="IP matched known malicious C&C server"
    )
```

**Run it:**
```bash
python send_alert.py
```

---

## 💻 Method 3: Using PowerShell

### Save as `send-alert.ps1`

```powershell
param(
    [Parameter(Mandatory=$true)][string]$SourceType,
    [Parameter(Mandatory=$true)][string]$Severity,
    [Parameter(Mandatory=$true)][string]$SourceIp,
    [Parameter(Mandatory=$true)][string]$DestinationIp,
    [Parameter(Mandatory=$true)][string]$Description
)

$url = "http://localhost:8081/api/alerts/ingest"

$body = @{
    sourceType = $SourceType
    severity = $Severity
    sourceIp = $SourceIp
    destinationIp = $DestinationIp
    description = $Description
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri $url -Method Post -Body $body -ContentType "application/json"
    $result = $response.Content | ConvertFrom-Json
    
    Write-Host "✓ Alert sent successfully!" -ForegroundColor Green
    Write-Host "  Alert ID: $($result.alertId)"
    Write-Host "  Status: $($result.status)"
} catch {
    Write-Host "✗ Error: $($_.Exception.Message)" -ForegroundColor Red
}
```

**Run it:**
```powershell
.\send-alert.ps1 -SourceType "FIREWALL" -Severity "CRITICAL" -SourceIp "203.0.113.45" -DestinationIp "10.0.1.50" -Description "DDoS attack detected"
```

---

## 🌐 Method 4: Using Postman

### Steps:

1. **Open Postman**
2. **Create new request:**
   - Method: `POST`
   - URL: `http://localhost:8081/api/alerts/ingest`
   - Header: `Content-Type: application/json`

3. **Body (raw JSON):**
```json
{
  "sourceType": "FIREWALL",
  "severity": "CRITICAL",
  "sourceIp": "203.0.113.45",
  "destinationIp": "10.0.1.50",
  "description": "DDoS attack detected - 10000 packets/sec from external IP"
}
```

4. **Click Send**

---

## 📊 Method 5: Bulk Alert Generation Script

### Save as `bulk_alerts.py`

```python
import requests
import json
import time
import random

def generate_bulk_alerts(count=10, interval=1):
    """Generate multiple alerts with different scenarios"""
    
    url = "http://localhost:8081/api/alerts/ingest"
    
    scenarios = [
        {
            "sourceType": "FIREWALL",
            "severity": "CRITICAL",
            "sourceIp": "203.0.113.45",
            "destinationIp": "10.0.1.50",
            "description": "DDoS attack detected - 10000 packets/sec"
        },
        {
            "sourceType": "CLOUD_SIEM",
            "severity": "HIGH",
            "sourceIp": "10.0.2.100",
            "destinationIp": "10.0.3.200",
            "description": "Unusual data access pattern - 500+ files accessed"
        },
        {
            "sourceType": "SPLUNK",
            "severity": "CRITICAL",
            "sourceIp": "192.168.100.50",
            "destinationIp": "10.0.5.100",
            "description": "Failed login attempts - possible brute force attack"
        },
        {
            "sourceType": "THREAT_FEED",
            "severity": "HIGH",
            "sourceIp": "198.51.100.25",
            "destinationIp": "10.0.4.75",
            "description": "IP matched known malicious C&C server"
        },
        {
            "sourceType": "CROWDSTRIKE",
            "severity": "HIGH",
            "sourceIp": "10.0.8.50",
            "destinationIp": "10.0.9.100",
            "description": "Suspicious process execution detected - possible malware"
        }
    ]
    
    headers = {"Content-Type": "application/json"}
    
    for i in range(count):
        scenario = random.choice(scenarios)
        
        try:
            response = requests.post(url, json=scenario, headers=headers, timeout=5)
            if response.status_code == 200:
                result = response.json()
                print(f"[{i+1}/{count}] ✓ Alert sent - {scenario['description'][:50]}...")
                print(f"       ID: {result.get('alertId')}")
            else:
                print(f"[{i+1}/{count}] ✗ Failed - Status {response.status_code}")
        except Exception as e:
            print(f"[{i+1}/{count}] ✗ Error: {str(e)}")
        
        if i < count - 1:
            time.sleep(interval)
    
    print(f"\n✓ Generated {count} alerts")

if __name__ == "__main__":
    print("Generating bulk alerts...")
    generate_bulk_alerts(count=10, interval=2)
```

**Run it:**
```bash
python bulk_alerts.py
```

---

## 🔍 Method 6: Check Alert via GET

### Retrieve a specific alert

```bash
# Get alert by ID (from POST response)
curl http://localhost:8083/api/incidents
```

**Response:**
```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "sourceType": "FIREWALL",
    "severity": "CRITICAL",
    "sourceIp": "203.0.113.45",
    "destinationIp": "10.0.1.50",
    "description": "DDoS attack detected",
    "timestamp": "2026-05-23T14:30:00Z",
    "status": "CREATED"
  }
]
```

---

## 📊 Alert Flow Through System

```
1. Send Alert via API
   └─→ POST /api/alerts/ingest

2. Alert Ingestion Service (8081)
   └─→ Publishes AlertIngestedEvent to RabbitMQ

3. Enrichment Service (8082)
   └─→ Enriches alert with context
   └─→ Publishes AlertEnrichedEvent

4. Incident Management (8083)
   └─→ Creates incident if critical
   └─→ Publishes IncidentCreatedEvent

5. Response Orchestration (8084)
   └─→ Triggers automated responses
   └─→ Publishes ResponseActionExecutedEvent

6. Notification Service (8086)
   └─→ Sends alerts to SOC team

7. Audit Service (8087)
   └─→ Logs all events for compliance

8. SOC Dashboard (3000)
   └─→ Displays real-time alerts & incidents
```

---

## 🧪 Quick Test

### Terminal 1: Generate Alert
```bash
curl -X POST http://localhost:8081/api/alerts/ingest \
  -H "Content-Type: application/json" \
  -d '{"sourceType":"FIREWALL","severity":"CRITICAL","sourceIp":"203.0.113.45","destinationIp":"10.0.1.50","description":"DDoS attack"}'
```

### Terminal 2: Check Incidents
```bash
curl http://localhost:8083/api/incidents
```

### Browser: View Dashboard
```
http://localhost:3000
```
Watch alerts appear in real-time!

---

## ⚙️ Severity Levels

| Level | Priority | Response |
|-------|----------|----------|
| LOW | Informational | Logged |
| MEDIUM | Moderate | Monitored |
| HIGH | Urgent | Investigated |
| CRITICAL | Emergency | Immediate Response |

---

## 🛠️ Troubleshooting

### Alert Service Not Responding
```bash
# Check if service is running
netstat -ano | findstr :8081

# Or from PowerShell
Get-NetTCPConnection -LocalPort 8081 -ErrorAction SilentlyContinue
```

### No Response from API
- Ensure service is on port 8081
- Check firewall rules
- Verify JSON format is correct

### Alerts Not in Dashboard
- Services may still be starting (wait 60 seconds)
- Check RabbitMQ is accessible
- Review service logs in their windows

---

## 📝 Notes

- Alerts are processed asynchronously via RabbitMQ
- Each alert generates a unique ID
- Alerts are correlated and enriched automatically
- Critical alerts trigger incident creation
- All events are audited for compliance

**Your SDA-Pro Alert Ingestion System is ready to receive security alerts!**
