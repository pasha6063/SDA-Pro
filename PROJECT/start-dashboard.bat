@echo off
REM SDA-Pro SOC Dashboard Startup Script
REM This script starts the SOC Dashboard on http://localhost:3000

setlocal enabledelayedexpansion

cd /d "%~dp0soc-dashboard"

echo.
echo ========================================
echo   SDA-Pro SOC Dashboard
echo ========================================
echo.
echo Starting Vite dev server...
echo Dashboard will be available at: http://localhost:3000
echo.
echo Press Ctrl+C to stop the server
echo.

npm run dev

pause
