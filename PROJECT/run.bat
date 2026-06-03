@echo off
REM SDA-Pro Build & Run Script (Windows)

echo.
echo ================================
echo SDA-Pro Build ^& Run Script
echo ================================
echo.

echo Checking prerequisites...

where docker >nul 2>&1
if errorlevel 1 (
    echo Error: Docker is not installed. Please install Docker to continue.
    exit /b 1
)

where docker-compose >nul 2>&1
if errorlevel 1 (
    docker compose version >nul 2>&1
    if errorlevel 1 (
        echo Error: Docker Compose is not installed. Please install Docker Compose to continue.
        exit /b 1
    )
)

echo Docker is installed
echo Docker Compose is installed
echo.

echo Building all services...
docker compose build --no-cache

echo.
echo Starting services...
docker compose up -d

echo.
echo Waiting for services to be healthy...
timeout /t 10 /nobreak

echo.
echo ================================
echo SDA-Pro is running!
echo ================================
echo.
echo Services available at:
echo   Alert Ingestion Service: http://localhost:8081
echo   Enrichment ^& Correlation: http://localhost:8082
echo   Incident Management:      http://localhost:8083
echo   Response Orchestration:    http://localhost:8084
echo   Threat Intel Service:      http://localhost:8085
echo   Notification Service:      http://localhost:8086
echo   Audit Service:             http://localhost:8087
echo   SOC Dashboard:             http://localhost:3000
echo   RabbitMQ Management:       http://localhost:15672 ^(guest/guest^)
echo   PostgreSQL:                localhost:5432
echo   Redis:                     localhost:6379
echo.
echo To view logs: docker compose logs -f
echo To stop: docker compose down
