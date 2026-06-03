#!/usr/bin/env powershell
# SDA-Pro Alert Generator
# Generates test security alerts and sends them to the Alert Ingestion Service

param(
    [int]$Count = 5,
    [int]$DelaySeconds = 2
)

function Send-Alert {
    param(
        [string]$SourceType,
        [string]$Severity,
        [string]$SourceIp,
        [string]$DestinationIp,
        [string]$Description
    )
    
    $url = "http://localhost:8081/api/alerts/ingest"
    
    $payload = @{
        sourceType = $SourceType
        severity = $Severity
        sourceIp = $SourceIp
        destinationIp = $DestinationIp
        description = $Description
    } | ConvertTo-Json
    
    try {
        $response = Invoke-WebRequest -Uri $url -Method Post -Body $payload `
            -ContentType "application/json" -ErrorAction Stop
        
        $result = $response.Content | ConvertFrom-Json
        
        Write-Host "✓ Alert sent successfully" -ForegroundColor Green
        Write-Host "  Type: $SourceType | Severity: $Severity" -ForegroundColor White
        Write-Host "  Description: $Description" -ForegroundColor Gray
        Write-Host "  Alert ID: $($result.alertId)" -ForegroundColor Cyan
        Write-Host ""
        
        return $true
    } catch {
        Write-Host "✗ Failed to send alert" -ForegroundColor Red
        Write-Host "  Error: $($_.Exception.Message)" -ForegroundColor Yellow
        Write-Host ""
        return $false
    }
}

# Alert scenarios
$scenarios = @(
    @{
        SourceType = "FIREWALL"
        Severity = "CRITICAL"
        SourceIp = "203.0.113.45"
        DestinationIp = "10.0.1.50"
        Description = "DDoS attack detected - 10000 packets/sec from external IP"
    },
    @{
        SourceType = "SPLUNK"
        Severity = "CRITICAL"
        SourceIp = "192.168.100.50"
        DestinationIp = "10.0.5.100"
        Description = "Failed login attempts detected - 50 failed attempts in 2 minutes from admin account"
    },
    @{
        SourceType = "CLOUD_SIEM"
        Severity = "HIGH"
        SourceIp = "10.0.2.100"
        DestinationIp = "10.0.3.200"
        Description = "Unusual data access pattern - employee accessing 500+ files in 5 minutes"
    },
    @{
        SourceType = "THREAT_FEED"
        Severity = "HIGH"
        SourceIp = "198.51.100.25"
        DestinationIp = "10.0.4.75"
        Description = "IP address matched known malicious C2 server - Trojan activity suspected"
    },
    @{
        SourceType = "CROWDSTRIKE"
        Severity = "HIGH"
        SourceIp = "10.0.8.50"
        DestinationIp = "10.0.9.100"
        Description = "Suspicious process execution detected - possible malware or ransomware"
    },
    @{
        SourceType = "FIREWALL"
        Severity = "HIGH"
        SourceIp = "192.168.200.15"
        DestinationIp = "10.0.10.200"
        Description = "Data exfiltration attempt - large data transfer to external IP detected"
    },
    @{
        SourceType = "SPLUNK"
        Severity = "MEDIUM"
        SourceIp = "10.0.15.50"
        DestinationIp = "10.0.16.100"
        Description = "Unusual login location detected - user logged in from multiple geographic locations within 1 hour"
    },
    @{
        SourceType = "CLOUD_SIEM"
        Severity = "MEDIUM"
        SourceIp = "10.0.20.30"
        DestinationIp = "10.0.21.40"
        Description = "Privilege escalation attempt - user attempting to access restricted resources"
    },
    @{
        SourceType = "FIREWALL"
        Severity = "LOW"
        SourceIp = "203.0.114.100"
        DestinationIp = "10.0.25.50"
        Description = "Port scan detected - potential reconnaissance activity from external IP"
    },
    @{
        SourceType = "THREAT_FEED"
        Severity = "MEDIUM"
        SourceIp = "198.51.101.50"
        DestinationIp = "10.0.30.75"
        Description = "Domain matched known phishing server - potential phishing campaign detected"
    }
)

# Main execution
Write-Host ""
Write-Host "╔════════════════════════════════════════════════════════════════════╗" -ForegroundColor Cyan
Write-Host "║            SDA-Pro Alert Generator                                 ║" -ForegroundColor Cyan
Write-Host "╚════════════════════════════════════════════════════════════════════╝" -ForegroundColor Cyan
Write-Host ""

Write-Host "Target: Alert Ingestion Service on http://localhost:8081" -ForegroundColor Yellow
Write-Host "Generating $Count alert(s)..." -ForegroundColor Yellow
Write-Host ""

# Check if service is available
try {
    $testUrl = "http://localhost:8081/api/alerts"
    $null = Invoke-WebRequest -Uri $testUrl -Method Get -ErrorAction SilentlyContinue -TimeoutSec 2
} catch {
    Write-Host "⚠️  Warning: Alert Ingestion Service may not be responding yet" -ForegroundColor Yellow
    Write-Host "Make sure port 8081 service is running" -ForegroundColor Yellow
    Write-Host ""
}

$successCount = 0
$failureCount = 0

# Generate alerts
for ($i = 1; $i -le $Count; $i++) {
    Write-Host "[$i/$Count] Sending alert..." -ForegroundColor Cyan
    
    # Pick a random scenario
    $scenario = $scenarios | Get-Random
    
    # Send the alert
    if (Send-Alert -SourceType $scenario.SourceType `
                   -Severity $scenario.Severity `
                   -SourceIp $scenario.SourceIp `
                   -DestinationIp $scenario.DestinationIp `
                   -Description $scenario.Description) {
        $successCount++
    } else {
        $failureCount++
    }
    
    # Delay between alerts
    if ($i -lt $Count) {
        Start-Sleep -Seconds $DelaySeconds
    }
}

# Summary
Write-Host "╔════════════════════════════════════════════════════════════════════╗" -ForegroundColor Green
Write-Host "║                    ALERT GENERATION COMPLETE                       ║" -ForegroundColor Green
Write-Host "╚════════════════════════════════════════════════════════════════════╝" -ForegroundColor Green
Write-Host ""

Write-Host "Results:" -ForegroundColor Cyan
Write-Host "  ✓ Successful: $successCount" -ForegroundColor Green
Write-Host "  ✗ Failed: $failureCount" -ForegroundColor Red
Write-Host ""

if ($successCount -gt 0) {
    Write-Host "Next Steps:" -ForegroundColor Green
    Write-Host "  1. Open dashboard: http://localhost:3000" -ForegroundColor White
    Write-Host "  2. View alerts and incidents in real-time" -ForegroundColor White
    Write-Host "  3. Watch as alerts are enriched and correlated" -ForegroundColor White
    Write-Host "  4. Check response orchestration actions" -ForegroundColor White
} else {
    Write-Host "Troubleshooting:" -ForegroundColor Yellow
    Write-Host "  • Ensure Alert Ingestion Service is running on port 8081" -ForegroundColor White
    Write-Host "  • Check firewall and port accessibility" -ForegroundColor White
    Write-Host "  • Review service startup logs for errors" -ForegroundColor White
}

Write-Host ""
