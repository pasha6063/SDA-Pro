@echo off
REM Generate Test Alerts for SDA-Pro
REM Sends security alerts to the Alert Ingestion Service on port 8081

setlocal enabledelayedexpansion

echo.
echo ========================================================================
echo     SDA-Pro Test Alert Generator
echo ========================================================================
echo.

set "ALERT_URL=http://localhost:8081/api/alerts/ingest"
set "COUNT=0"
set "SUCCESS=0"

echo Generating 5 test security alerts...
echo.

REM Alert 1: DDoS Attack
echo [1/5] Sending: DDoS Attack Alert...
curl -s -X POST !ALERT_URL! ^
  -H "Content-Type: application/json" ^
  -d "{\"sourceType\":\"FIREWALL\",\"severity\":\"CRITICAL\",\"sourceIp\":\"203.0.113.45\",\"destinationIp\":\"10.0.1.50\",\"description\":\"DDoS attack detected - 10000 packets/sec from external IP\"}" > nul
if !errorlevel! equ 0 (
    echo [OK] Alert 1 sent
    set /a SUCCESS=!SUCCESS!+1
) else (
    echo [FAILED] Alert 1 could not be sent
)
echo.

REM Alert 2: Brute Force
echo [2/5] Sending: Credential Brute Force Alert...
curl -s -X POST !ALERT_URL! ^
  -H "Content-Type: application/json" ^
  -d "{\"sourceType\":\"SPLUNK\",\"severity\":\"CRITICAL\",\"sourceIp\":\"192.168.100.50\",\"destinationIp\":\"10.0.5.100\",\"description\":\"Failed login attempts - 50 attempts in 2 minutes on admin account\"}" > nul
if !errorlevel! equ 0 (
    echo [OK] Alert 2 sent
    set /a SUCCESS=!SUCCESS!+1
) else (
    echo [FAILED] Alert 2 could not be sent
)
echo.

REM Alert 3: Data Exfiltration
echo [3/5] Sending: Data Exfiltration Alert...
curl -s -X POST !ALERT_URL! ^
  -H "Content-Type: application/json" ^
  -d "{\"sourceType\":\"CLOUD_SIEM\",\"severity\":\"HIGH\",\"sourceIp\":\"10.0.2.100\",\"destinationIp\":\"10.0.3.200\",\"description\":\"Unusual data access pattern - 500+ files accessed in 5 minutes\"}" > nul
if !errorlevel! equ 0 (
    echo [OK] Alert 3 sent
    set /a SUCCESS=!SUCCESS!+1
) else (
    echo [FAILED] Alert 3 could not be sent
)
echo.

REM Alert 4: Malicious IP
echo [4/5] Sending: Threat Feed Alert...
curl -s -X POST !ALERT_URL! ^
  -H "Content-Type: application/json" ^
  -d "{\"sourceType\":\"THREAT_FEED\",\"severity\":\"HIGH\",\"sourceIp\":\"198.51.100.25\",\"destinationIp\":\"10.0.4.75\",\"description\":\"IP address matched known malicious C2 server - Trojan activity suspected\"}" > nul
if !errorlevel! equ 0 (
    echo [OK] Alert 4 sent
    set /a SUCCESS=!SUCCESS!+1
) else (
    echo [FAILED] Alert 4 could not be sent
)
echo.

REM Alert 5: Malware Detection
echo [5/5] Sending: Malware Detection Alert...
curl -s -X POST !ALERT_URL! ^
  -H "Content-Type: application/json" ^
  -d "{\"sourceType\":\"CROWDSTRIKE\",\"severity\":\"HIGH\",\"sourceIp\":\"10.0.8.50\",\"destinationIp\":\"10.0.9.100\",\"description\":\"Suspicious process execution detected - possible malware or ransomware\"}" > nul
if !errorlevel! equ 0 (
    echo [OK] Alert 5 sent
    set /a SUCCESS=!SUCCESS!+1
) else (
    echo [FAILED] Alert 5 could not be sent
)
echo.

echo ========================================================================
echo                     ALERT GENERATION COMPLETE
echo ========================================================================
echo.
echo Results: !SUCCESS!/5 alerts sent successfully
echo.
echo Next Steps:
echo   1. Open Dashboard: http://localhost:3000
echo   2. Watch alerts appear in real-time
echo   3. Check incidents being created and correlated
echo   4. Monitor response orchestration actions
echo.
pause
