#!/bin/bash
set -e

echo "================================"
echo "SDA-Pro Build & Run Script"
echo "================================"

# Check prerequisites
echo "Checking prerequisites..."

if ! command -v docker &> /dev/null; then
    echo "❌ Docker is not installed. Please install Docker to continue."
    exit 1
fi

if ! command -v docker-compose &> /dev/null && ! docker compose version &> /dev/null; then
    echo "❌ Docker Compose is not installed. Please install Docker Compose to continue."
    exit 1
fi

echo "✓ Docker is installed"
echo "✓ Docker Compose is installed"

# Build all services
echo ""
echo "Building all services..."
docker compose build --no-cache

# Start services
echo ""
echo "Starting services..."
docker compose up -d

# Wait for services to be ready
echo ""
echo "Waiting for services to be healthy..."
sleep 10

# Run database migrations
echo ""
echo "Running database migrations..."
docker compose exec postgres psql -U sdapro -d sdapro -f /docker-entrypoint-initdb.d/init.sql

echo ""
echo "================================"
echo "✓ SDA-Pro is running!"
echo "================================"
echo ""
echo "Services available at:"
echo "  Alert Ingestion Service: http://localhost:8081"
echo "  Enrichment & Correlation: http://localhost:8082"
echo "  Incident Management:      http://localhost:8083"
echo "  Response Orchestration:    http://localhost:8084"
echo "  Threat Intel Service:      http://localhost:8085"
echo "  Notification Service:      http://localhost:8086"
echo "  Audit Service:             http://localhost:8087"
echo "  SOC Dashboard:             http://localhost:3000"
echo "  RabbitMQ Management:       http://localhost:15672 (guest/guest)"
echo "  PostgreSQL:                localhost:5432"
echo "  Redis:                     localhost:6379"
echo ""
echo "To view logs: docker compose logs -f"
echo "To stop: docker compose down"
