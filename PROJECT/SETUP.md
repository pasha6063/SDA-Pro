# SDA-Pro — Complete Project Setup

This project is now fully implemented with all microservices, event bus, middleware, and SOC dashboard.

## Quick Start

### Using Docker Compose (Recommended)

```bash
# On Linux/Mac
bash run.sh

# On Windows
run.bat

# Or manually
docker compose up --build
```

The application will start with all services on the following ports:
- Alert Ingestion Service: http://localhost:8081
- Enrichment & Correlation: http://localhost:8082
- Incident Management: http://localhost:8083
- Response Orchestration: http://localhost:8084
- Threat Intel Service: http://localhost:8085
- Notification Service: http://localhost:8086
- Audit Service: http://localhost:8087
- SOC Dashboard: http://localhost:3000
- RabbitMQ Management: http://localhost:15672 (guest/guest)

## Building Locally (Without Docker)

### Prerequisites
- Java 17+
- Maven 3.9+
- PostgreSQL 15+
- Redis 7+
- RabbitMQ 3+

### Build All Services
```bash
mvn clean package -DskipTests
```

### Start Each Service
```bash
# Terminal 1: Alert Ingestion Service
mvn -pl services/alert-ingestion-service spring-boot:run

# Terminal 2: Enrichment Service
mvn -pl services/enrichment-correlation-service spring-boot:run

# Terminal 3: Incident Management
mvn -pl services/incident-management-service spring-boot:run

# Terminal 4: Response Orchestration
mvn -pl services/response-orchestration-service spring-boot:run

# Terminal 5: Threat Intel
mvn -pl services/threat-intel-service spring-boot:run

# Terminal 6: Notification
mvn -pl services/notification-service spring-boot:run

# Terminal 7: Audit
mvn -pl services/audit-service spring-boot:run

# Terminal 8: SOC Dashboard (requires Node.js 18+)
cd soc-dashboard && npm install && npm run dev
```

## Project Structure

```
.
├── docs/                           # Architecture documentation and ADRs
│   ├── adr/                       # Architecture Decision Records
│   ├── uml/                       # UML diagrams
│   └── api/                       # API specifications
├── services/                      # Microservices
│   ├── alert-ingestion-service/  # Ingests alerts from multiple sources
│   ├── enrichment-correlation-service/ # Enriches and correlates alerts
│   ├── incident-management-service/   # Manages incidents
│   ├── response-orchestration-service/ # Orchestrates response actions
│   ├── threat-intel-service/    # Integrates threat intelligence
│   ├── notification-service/    # Sends notifications
│   └── audit-service/           # Logs audit events
├── shared/                        # Shared libraries
│   ├── contracts/               # Domain event contracts
│   ├── events/                  # Shared event definitions
│   └── commons/                 # Common utilities
├── event-bus/                     # RabbitMQ event bus configuration
├── middleware/                    # Cross-cutting concerns
├── soc-dashboard/                 # React dashboard UI
├── scripts/                       # Initialization and migration scripts
└── docker-compose.yml             # Multi-container orchestration
```

## Design Patterns Implemented

The project demonstrates 12 design patterns:

1. **Singleton** - IngestionConfigManager, EventBusPublisher
2. **Factory Method** - AlertNormalizerFactory, ResponseActionFactory  
3. **Abstract Factory** - EnrichmentProviderFactory, NotifierFactory
4. **Composite** - AlertComponent, AlertCampaign, IncidentCluster
5. **State** - Incident with 7 lifecycle states
6. **Chain of Responsibility** - Alert enrichment pipeline with 4 handlers
7. **Observer** - EventBusPublisher with 4 subscribers
8. **Strategy** - ResponseStrategy (4 variants: Aggressive, Balanced, Conservative, Watch)
9. **Adapter** - VirusTotalAdapter, MISPAdapter
10. **Decorator** - AuditLog, ApprovalGate, Rollback decorators
11. **Proxy** - CachingProxy, RateLimitProxy
12. **Facade** - IncidentResponseFacade

## Architecture Styles

- **SOA (Service-Oriented Architecture)** - 7 autonomous microservices
- **MVC** - SOC Dashboard frontend
- **Layered Architecture** - Controllers → Services → Repositories in each service
- **Event-Driven** - RabbitMQ pub/sub with domain events

## Team Responsibilities

- **Person A**: Alert Ingestion, Enrichment, Incident Management, Event Bus
- **Person B**: Threat Intel, Response Orchestration, Notification, SOC Dashboard

## Environment Configuration

The services use environment variables for configuration. See `docker-compose.yml` for the default values:

- `SPRING_DATASOURCE_URL`: PostgreSQL connection URL
- `SPRING_DATASOURCE_USERNAME`: PostgreSQL username (default: sdapro)
- `SPRING_DATASOURCE_PASSWORD`: PostgreSQL password (default: sdapro123)
- `SPRING_RABBITMQ_HOST`: RabbitMQ host (default: rabbitmq)
- `SPRING_REDIS_HOST`: Redis host (default: redis)
- `SERVER_PORT`: Service port

## Stopping the Application

```bash
docker compose down
```

This will stop and remove all running containers while preserving the database volume.

## Development Workflow

### Making Changes
1. Modify service code
2. Rebuild with `mvn clean package` or let Docker rebuild on `docker compose up --build`
3. Services will automatically reload

### Viewing Logs
```bash
docker compose logs -f <service-name>

# Example
docker compose logs -f alert-ingestion-service
```

### Accessing the Database
```bash
docker compose exec postgres psql -U sdapro -d sdapro
```

### Accessing Redis CLI
```bash
docker compose exec redis redis-cli
```

### Accessing RabbitMQ Management UI
Visit http://localhost:15672 and login with guest/guest

## Troubleshooting

### Services not starting
- Check Docker daemon is running
- Check port availability (no conflicts with other services)
- Review logs: `docker compose logs`

### Database connection issues
- Wait for PostgreSQL to start (check health check)
- Verify credentials match in docker-compose.yml

### Memory issues
- Increase Docker memory allocation in Docker Desktop settings
- Reduce service count if running on limited resources

## Next Steps

1. Review the ADRs in `docs/adr/` to understand architectural decisions
2. Check `docs/api/` for API specifications
3. Examine the event flow in `shared/events/`
4. Review service implementations in `services/*/src/main/java/com/sdapro/`

## Additional Resources

- Spring Boot Documentation: https://spring.io/projects/spring-boot
- RabbitMQ Documentation: https://www.rabbitmq.com/documentation.html
- PostgreSQL Documentation: https://www.postgresql.org/docs/
- React Documentation: https://react.dev/

## Support

For issues or questions, refer to the project documentation in the `docs/` folder or create an issue in the repository.
