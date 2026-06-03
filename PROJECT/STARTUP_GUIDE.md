# SDA-Pro Complete Setup Guide

## 🎯 Current Status

### ✅ RUNNING NOW
- **SOC Dashboard (Frontend)**: http://localhost:3000
  - React 18 + Vite
  - Real-time alert & incident monitoring
  - Running in dev server mode

### 🔨 BUILD STATUS
- **Shared Library**: ✅ Compiled and installed to Maven repository
- **All Service Code**: ✅ Complete and ready
- **Event Bus**: ✅ Configured
- **Middleware**: ✅ Ready

### ⚠️ ENVIRONMENT NOTES
- **Java**: JDK 24.0.2 (installed)
- **Maven**: 3.9.6 (installed)
- **Docker**: Not available on this system
- **Services Required**: PostgreSQL, RabbitMQ, Redis (not currently running)

---

## 🚀 Quick Start Options

### Option 1: Run with Docker Compose (RECOMMENDED - if Docker becomes available)

```bash
docker-compose up -d
```

This will automatically:
- Build all 7 microservices with correct Java version
- Start PostgreSQL database
- Start RabbitMQ message broker  
- Start Redis cache
- Launch all services on ports 8081-8087

### Option 2: Run Services Locally (No Docker Required)

**Prerequisites**: Need to install/start these services locally first:
- PostgreSQL 15+
- RabbitMQ 3.x
- Redis 7.x (optional)

Then run:
```powershell
.\start-services.ps1
```

This will:
- Build services individually
- Start each in a separate PowerShell window
- Auto-configure for local databases
- Show startup logs in real-time

### Option 3: Run Frontend Only (Current Setup)

Frontend is already running and accessible at: **http://localhost:3000**

---

## 📋 Complete Architecture

### Microservices (Port Mapping)
| Service | Port | Purpose |
|---------|------|---------|
| Alert Ingestion | 8081 | Ingest alerts from multiple sources |
| Enrichment & Correlation | 8082 | Enrich and correlate alerts |
| Incident Management | 8083 | Create and manage incidents |
| Response Orchestration | 8084 | Orchestrate automated responses |
| Threat Intelligence | 8085 | Enrich with threat data |
| Notification Service | 8086 | Send notifications |
| Audit Service | 8087 | Log all events for compliance |
| **SOC Dashboard** | **3000** | **Web UI for monitoring** |

### Infrastructure (Required)
- **PostgreSQL**: localhost:5432 (database)
- **RabbitMQ**: localhost:5672 (message broker)
  - Admin UI: localhost:15672
- **Redis**: localhost:6379 (cache - optional)

### Event Flow
```
Alerts → Alert Ingestion → RabbitMQ Exchange "alert.events"
  ↓
Enrichment Service (subscribes to alert.ingested queue)
  ↓
Incident Management (subscribes to alert.enriched queue)
  ↓
Response Orchestration (subscribes to incident.created queue)
  ↓
Notification Service (subscribes to response.executed queue)
  ↓
Audit Service (listens to all events)
```

---

## 📦 Deployment Options

### Option A: Docker Compose (Best for Production)
```bash
docker-compose up -d    # Start all services
docker-compose logs -f  # View logs
docker-compose down     # Stop services
```

### Option B: Individual Service JAR Files
```bash
# Build all services
mvn clean package -DskipTests

# Run individual service
cd services/alert-ingestion-service
java -jar target/alert-ingestion-service-1.0.0.jar
```

### Option C: Spring Boot Maven Plugin
```bash
# Build and run single service
mvn spring-boot:run -DskipTests
```

---

## 🔧 Configuration

### Database Connection
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/sda_pro
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### RabbitMQ Connection
```properties
spring.rabbitmq.host=localhost
spring.rabbitmq.port=5672
spring.rabbitmq.username=guest
spring.rabbitmq.password=guest
```

### Server Ports
Each service runs on distinct port:
- Alert Ingestion: 8081
- Enrichment: 8082
- Incident: 8083
- Response: 8084
- Threat Intel: 8085
- Notification: 8086
- Audit: 8087

---

## 🧪 Testing the System

### 1. Test Frontend
```bash
Open http://localhost:3000 in browser
```

### 2. Test Alert Ingestion Service (once running)
```bash
curl -X POST http://localhost:8081/api/alerts/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "sourceType": "SPLUNK",
    "severity": "HIGH",
    "sourceIp": "192.168.1.100",
    "destinationIp": "10.0.0.1",
    "description": "Test alert"
  }'
```

### 3. Verify Event Flow
```bash
# Check RabbitMQ admin panel
Open http://localhost:15672
Default: guest/guest
```

---

## 📚 Project Structure

```
SDA-Pro/
├── docker-compose.yml          # Infrastructure as Code
├── README.md                    # This file
├── start-services.ps1           # Local startup script
├── setup-and-run.ps1            # Setup script
├── docs/                        # Documentation & diagrams
│   ├── adr/                    # Architecture Decision Records
│   ├── uml/                    # System diagrams
│   └── api/                    # API specifications
├── shared/                      # Shared library (contracts, events)
├── event-bus/                   # RabbitMQ configuration
├── middleware/                  # Cross-cutting concerns
├── services/                    # 7 Microservices
│   ├── alert-ingestion-service/
│   ├── enrichment-correlation-service/
│   ├── incident-management-service/
│   ├── response-orchestration-service/
│   ├── threat-intel-service/
│   ├── notification-service/
│   └── audit-service/
├── soc-dashboard/               # React frontend (port 3000)
└── scripts/
    └── migration/              # Database initialization
```

---

## 🐛 Troubleshooting

### Maven Build Fails with "ExceptionInInitializerError"
- **Cause**: JDK 24 compatibility issue with Maven compiler
- **Solution**: Try with Maven opts: `$env:MAVEN_OPTS="-XX:+IgnoreUnrecognizedVMOptions"`
- **Alternative**: Use Docker for builds (JDK selection handled automatically)

### Services Can't Connect to RabbitMQ
- **Check**: Is RabbitMQ running on localhost:5672?
- **Verify**: `docker ps` or check service logs
- **Fix**: Start RabbitMQ: `docker run -d -p 5672:5672 -p 15672:15672 rabbitmq:3-management`

### Frontend Shows "Connection Refused" Errors
- **Cause**: Backend services not running
- **Expected**: This is normal if services aren't started
- **Solution**: Start backend services (Docker or local)

### Database Connection Errors
- **Check**: Is PostgreSQL running?
- **Verify**: `psql -U postgres -h localhost -d sda_pro`
- **Create DB**: `createdb sda_pro`
- **Run Migration**: `psql -U postgres sda_pro < scripts/migration/init.sql`

---

## 📞 Next Steps

1. **If Docker is available**:
   ```bash
   docker-compose up -d
   ```

2. **If Docker is NOT available**:
   - Install PostgreSQL, RabbitMQ, Redis locally, OR
   - Access frontend at http://localhost:3000 for UI preview

3. **To run services locally** (without Docker):
   ```powershell
   .\start-services.ps1
   ```

4. **View logs** for any service:
   ```bash
   docker-compose logs -f <service-name>
   ```

---

## 📖 Architecture Documentation

See `/docs/` directory for:
- **ADR-001.md**: Microservices Architecture
- **ADR-002.md**: Event-Driven Design
- **ADR-003.md**: Database Strategy
- **ADR-004.md**: Security Architecture
- **ADR-005.md**: Deployment Strategy
- **UML Diagrams**: System architecture, class diagrams, sequence diagrams

---

## 🛠️ Development Commands

```bash
# Build specific service
mvn clean package -DskipTests -f services/alert-ingestion-service/pom.xml

# Run tests
mvn test -f services/alert-ingestion-service/pom.xml

# Check dependencies
mvn dependency:tree

# Clean all builds
mvn clean -pl shared,event-bus,middleware,services/alert-ingestion-service -DskipTests
```

---

**Last Updated**: May 23, 2026  
**Status**: ✅ Frontend Running | 🔧 Backend Ready | ⏳ Awaiting Infrastructure
