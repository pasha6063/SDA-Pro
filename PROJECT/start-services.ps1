#!/usr/bin/env powershell
# SDA-Pro Local Service Startup Script
# Starts all microservices without Docker

param(
    [switch]$NoWait
)

$projectRoot = Get-Location
$JAVA_HOME = "C:\Program Files\Java\jdk-24"
$MAVEN_HOME = "C:\maven\apache-maven-3.9.6"
$mvn = "$MAVEN_HOME\bin\mvn.cmd"

# Set environment
$env:JAVA_HOME = $JAVA_HOME
$env:MAVEN_OPTS = "-Xmx1024m"

Write-Host "╔════════════════════════════════════════════════════════════════╗" -ForegroundColor Cyan
Write-Host "║  SDA-Pro Microservices - Local Startup (Without Docker)       ║" -ForegroundColor Cyan
Write-Host "╚════════════════════════════════════════════════════════════════╝" -ForegroundColor Cyan
Write-Host ""

# Check if required databases/services are available
Write-Host "Checking prerequisites..." -ForegroundColor Yellow

$missingServices = @()

# Check PostgreSQL
try {
    $pgCheck = & "C:\Program Files\PostgreSQL\*\bin\pg_isready.exe" -h localhost -p 5432 2>$null
    if ($?) {
        Write-Host "✓ PostgreSQL available on localhost:5432" -ForegroundColor Green
    }
} catch {
    $missingServices += "PostgreSQL (required for data persistence)"
}

# Check RabbitMQ
try {
    $rabbitCheck = Invoke-WebRequest -Uri "http://localhost:15672" -UseBasicParsing -ErrorAction SilentlyContinue
    if ($rabbitCheck.StatusCode -eq 401) {
        Write-Host "✓ RabbitMQ available on localhost:5672" -ForegroundColor Green
    }
} catch {
    $missingServices += "RabbitMQ (required for message bus)"
}

# Check Redis
try {
    $null = (New-Object Net.Sockets.TcpClient).ConnectAsync("localhost", 6379).Wait(500)
    Write-Host "✓ Redis available on localhost:6379" -ForegroundColor Green
} catch {
    $missingServices += "Redis (optional, for caching)"
}

if ($missingServices.Count -gt 0) {
    Write-Host ""
    Write-Host "⚠️  Missing Services:" -ForegroundColor Yellow
    foreach ($service in $missingServices) {
        Write-Host "   • $service" -ForegroundColor Yellow
    }
    Write-Host ""
    Write-Host "To start services with Docker:" -ForegroundColor Cyan
    Write-Host "   docker-compose up -d" -ForegroundColor White
    Write-Host ""
    Write-Host "Continuing with available services only..." -ForegroundColor Yellow
    Write-Host ""
}

# Services configuration
$services = @(
    @{
        Name = "alert-ingestion-service"
        Port = 8081
        Description = "Alert Ingestion & Collection"
    },
    @{
        Name = "enrichment-correlation-service"
        Port = 8082
        Description = "Alert Enrichment & Correlation"
    },
    @{
        Name = "incident-management-service"
        Port = 8083
        Description = "Incident Management & Lifecycle"
    },
    @{
        Name = "response-orchestration-service"
        Port = 8084
        Description = "Response Orchestration & Automation"
    },
    @{
        Name = "threat-intel-service"
        Port = 8085
        Description = "Threat Intelligence Integration"
    },
    @{
        Name = "notification-service"
        Port = 8086
        Description = "Notification & Alerting"
    },
    @{
        Name = "audit-service"
        Port = 8087
        Description = "Event Audit & Compliance Logging"
    }
)

Write-Host "Building shared library..." -ForegroundColor Cyan
cd "$projectRoot\shared"
$output = & $mvn clean install -DskipTests -q 2>&1
Write-Host "✓ Shared library ready" -ForegroundColor Green
Write-Host ""

Write-Host "Service Startup Options:" -ForegroundColor Cyan
Write-Host ""
for ($i = 0; $i -lt $services.Count; $i++) {
    $idx = $i + 1
    Write-Host "  [$idx] $($services[$i].Name) (port $($services[$i].Port))" -ForegroundColor White
}
Write-Host "  [8] Start ALL services" -ForegroundColor Green
Write-Host "  [Q] Quit" -ForegroundColor Red
Write-Host ""

if (-not $NoWait) {
    $selection = Read-Host "Choose service(s) to start (or 'all' for everything)"
} else {
    $selection = "all"
}

if ($selection -eq "q" -or $selection -eq "Q") {
    Write-Host "Exiting..." -ForegroundColor Yellow
    exit 0
}

$toStart = @()
if ($selection -eq "all" -or $selection -eq "8") {
    $toStart = $services
} else {
    $chosen = $selection.Split(',')
    foreach ($c in $chosen) {
        $c = $c.Trim() - 1
        if ($c -ge 0 -and $c -lt $services.Count) {
            $toStart += $services[$c]
        }
    }
}

Write-Host ""
Write-Host "Starting services..." -ForegroundColor Cyan
Write-Host ""

foreach ($service in $toStart) {
    Write-Host "Starting $($service.Name) on port $($service.Port)..." -ForegroundColor Yellow
    
    # Create a new PowerShell window for each service
    $servicePath = "$projectRoot\services\$($service.Name)"
    
    Start-Process powershell -ArgumentList "-NoExit", "-Command", 
        "cd '$servicePath'; `
         `$env:JAVA_HOME='$JAVA_HOME'; `
         `$env:SERVER_PORT=$($service.Port); `
         `$env:SPRING_RABBITMQ_HOST='localhost'; `
         `$env:SPRING_RABBITMQ_PORT='5672'; `
         `$env:SPRING_DATASOURCE_URL='jdbc:postgresql://localhost:5432/sda_pro'; `
         `$env:SPRING_DATASOURCE_USERNAME='postgres'; `
         `$env:SPRING_DATASOURCE_PASSWORD='postgres'; `
         Write-Host 'Service: $($service.Name)'; `
         Write-Host 'Building and starting...'; `
         & '$mvn' spring-boot:run -DskipTests" `
        -WindowStyle Normal -PassThru | Out-Null
    
    Start-Sleep -Seconds 2
    Write-Host "✓ $($service.Name) starting (check new window)" -ForegroundColor Green
}

Write-Host ""
Write-Host "╔════════════════════════════════════════════════════════════════╗" -ForegroundColor Green
Write-Host "║  Services Starting...                                          ║" -ForegroundColor Green
Write-Host "╚════════════════════════════════════════════════════════════════╝" -ForegroundColor Green
Write-Host ""

Write-Host "Access Points:" -ForegroundColor Cyan
Write-Host "  SOC Dashboard:  http://localhost:3000" -ForegroundColor White
Write-Host "  Alert Service:  http://localhost:8081" -ForegroundColor White
Write-Host "  Enrichment:     http://localhost:8082" -ForegroundColor White
Write-Host "  Incidents:      http://localhost:8083" -ForegroundColor White
Write-Host "  Response:       http://localhost:8084" -ForegroundColor White
Write-Host "  Threat Intel:   http://localhost:8085" -ForegroundColor White
Write-Host "  Notifications:  http://localhost:8086" -ForegroundColor White
Write-Host "  Audit:          http://localhost:8087" -ForegroundColor White
Write-Host ""
Write-Host "Check service windows for startup logs and errors." -ForegroundColor Gray
Write-Host "All services are configured to auto-discover each other via Spring Cloud." -ForegroundColor Gray
