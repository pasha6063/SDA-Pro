# SDA-Pro SOC Dashboard Startup Script (PowerShell)
# This script starts the SOC Dashboard on http://localhost:3000 and keeps it running

Write-Host "========================================"
Write-Host "  SDA-Pro SOC Dashboard"
Write-Host "========================================"
Write-Host ""
Write-Host "Starting Vite dev server..."
Write-Host "Dashboard will be available at: http://localhost:3000"
Write-Host ""
Write-Host "Press Ctrl+C to stop the server"
Write-Host ""

Set-Location -Path "$PSScriptRoot\soc-dashboard"

# Install dependencies if needed
if (-not (Test-Path "node_modules")) {
    Write-Host "Installing dependencies..."
    npm install
}

# Start the dev server
npm run dev
