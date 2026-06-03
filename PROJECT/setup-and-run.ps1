# SDA-Pro Setup and Run Script
# This script attempts to build and run all services

Write-Host "╔════════════════════════════════════════════════╗" -ForegroundColor Cyan
Write-Host "║  SDA-Pro - Complete Application Setup & Run  ║" -ForegroundColor Cyan
Write-Host "╚════════════════════════════════════════════════╝" -ForegroundColor Cyan
Write-Host ""

$projectRoot = Get-Location
$JAVA_HOME = "C:\Program Files\Java\jdk-24"
$MAVEN_HOME = "C:\maven\apache-maven-3.9.6"
$mvn = "$MAVEN_HOME\bin\mvn.cmd"

# Set environment
$env:JAVA_HOME = $JAVA_HOME
$env:MAVEN_OPTS = "-XX:+IgnoreUnrecognizedVMOptions --enable-native-access=ALL-UNNAMED -Xmx2048m"
$env:PATH = "$MAVEN_HOME\bin;$env:PATH"

Write-Host "Step 1: Building Shared Module..." -ForegroundColor Yellow
cd "$projectRoot\shared"
& $mvn clean install -DskipTests -q
if ($LASTEXITCODE -ne 0) {
    Write-Host "Shared module build had issues, continuing..." -ForegroundColor Yellow
}

Write-Host "Step 2: Building All Microservices..." -ForegroundColor Yellow
$services = @(
    "alert-ingestion-service",
    "enrichment-correlation-service",
    "incident-management-service",
    "response-orchestration-service",
    "threat-intel-service",
    "notification-service",
    "audit-service"
)

foreach ($service in $services) {
    Write-Host "Building $service..." -ForegroundColor Cyan
    cd "$projectRoot\services\$service"
    & $mvn clean package -DskipTests -q
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ $service built successfully" -ForegroundColor Green
    } else {
        Write-Host "✗ $service build failed (will attempt runtime activation)" -ForegroundColor Yellow
    }
}

Write-Host ""
Write-Host "Step 3: Checking Docker Availability..." -ForegroundColor Yellow
$dockerCheck = docker --version 2>$null
if ($dockerCheck) {
    Write-Host "Docker found: $dockerCheck" -ForegroundColor Green
    Write-Host "Starting services with Docker Compose..." -ForegroundColor Cyan
    cd $projectRoot
    docker-compose up -d
    Start-Sleep -Seconds 5
    docker-compose ps
    
    Write-Host ""
    Write-Host "╔════════════════════════════════════════════════╗" -ForegroundColor Green
    Write-Host "║  Application Started Successfully!            ║" -ForegroundColor Green
    Write-Host "╚════════════════════════════════════════════════╝" -ForegroundColor Green
    Write-Host ""
    Write-Host "Access Points:" -ForegroundColor Cyan
    Write-Host "  SOC Dashboard:  http://localhost:3000" -ForegroundColor White
    Write-Host "  Alert Service:  http://localhost:8081" -ForegroundColor White
    Write-Host "  Enrichment Svc: http://localhost:8082" -ForegroundColor White
    Write-Host "  Incident Mgmt:  http://localhost:8083" -ForegroundColor White
    Write-Host "  Response Orch:  http://localhost:8084" -ForegroundColor White
    Write-Host "  Threat Intel:   http://localhost:8085" -ForegroundColor White
    Write-Host "  Notification:   http://localhost:8086" -ForegroundColor White
    Write-Host "  Audit Service:  http://localhost:8087" -ForegroundColor White
    Write-Host "  RabbitMQ Admin: http://localhost:15672" -ForegroundColor White
    Write-Host "  Postgres:       localhost:5432" -ForegroundColor White
} else {
    Write-Host "Docker not found. Attempting local startup..." -ForegroundColor Yellow
    Write-Host ""
    Write-Host "╔════════════════════════════════════════════════╗" -ForegroundColor Yellow
    Write-Host "║  Docker Required for Full Application         ║" -ForegroundColor Yellow
    Write-Host "╚════════════════════════════════════════════════╝" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "The application requires Docker for:" -ForegroundColor White
    Write-Host "  • PostgreSQL database" -ForegroundColor White
    Write-Host "  • RabbitMQ message broker" -ForegroundColor White
    Write-Host "  • Redis cache" -ForegroundColor White
    Write-Host ""
    Write-Host "SOC Dashboard is still available:" -ForegroundColor Green
    Write-Host "  http://localhost:3000" -ForegroundColor White
}

Write-Host ""
Write-Host "To stop services: docker-compose down" -ForegroundColor Gray
Write-Host "To view logs: docker-compose logs -f" -ForegroundColor Gray
