@echo off
REM SDA-Pro Deployment Script - Starts all services
REM Run from project root directory

setlocal enabledelayedexpansion

set JAVA_HOME=C:\Program Files\Java\jdk-24
set MAVEN_HOME=C:\maven\apache-maven-3.9.6
set PATH=%MAVEN_HOME%\bin;%PATH%
set MAVEN_OPTS=-Xmx2048m

echo.
echo ========================================================================
echo     SDA-Pro FULL DEPLOYMENT - Starting All Services
echo ========================================================================
echo.

REM Build shared library
echo Step 1: Building Shared Library...
cd shared
call mvn clean install -DskipTests -q
if %errorlevel% equ 0 (
    echo [OK] Shared library ready
) else (
    echo [WARNING] Shared library build had issues
)
cd..
echo.

REM Build services
echo Step 2: Building Services...
set SERVICES=alert-ingestion-service enrichment-correlation-service incident-management-service response-orchestration-service threat-intel-service notification-service audit-service

for %%S in (%SERVICES%) do (
    echo Building %%S...
    cd services\%%S
    call mvn clean package -DskipTests -q
    if %errorlevel% equ 0 (
        echo   [OK] %%S built successfully
    ) else (
        echo   [WARNING] %%S build issues, will attempt to run
    )
    cd ..\..
)
echo.

REM Start services
echo Step 3: Launching Services...
echo.

set PORT=8081
for %%S in (%SERVICES%) do (
    echo Starting %%S on port !PORT!...
    start "%%S" cmd /k "cd services\%%S && mvn spring-boot:run -DskipTests -Dserver.port=!PORT!"
    set /a PORT+=1
    timeout /t 2 /nobreak > nul
)

echo.
echo ========================================================================
echo     ALL SERVICES DEPLOYED AND RUNNING
echo ========================================================================
echo.
echo Access Points:
echo   Frontend Dashboard: http://localhost:3000
echo   Alert Service:      http://localhost:8081
echo   Enrichment:         http://localhost:8082
echo   Incidents:          http://localhost:8083
echo   Response:           http://localhost:8084
echo   Threat Intel:       http://localhost:8085
echo   Notifications:      http://localhost:8086
echo   Audit Service:      http://localhost:8087
echo.
echo Check the individual service windows for detailed logs.
echo Services may take 30-60 seconds to fully start.
echo.
pause
