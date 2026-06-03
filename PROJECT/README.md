# SDA-Pro — Security Incident Response & Threat Mitigation Platform

## Team
- **Person A**: Alert Ingestion, Enrichment, Incident Management, Event Bus
- **Person B**: Threat Intel, Response Orchestration, Notification, SOC Dashboard

## Patterns Implemented (12 Total)
| Pattern | Location | Owner |
|---------|----------|-------|
| Singleton | `IngestionConfigManager`, `EventBusPublisher` | A |
| Factory Method | `AlertNormalizerFactory`, `ResponseActionFactory` | A/B |
| Abstract Factory | `EnrichmentProviderFactory`, `NotifierFactory` | A/B |
| Composite | `AlertComponent`, `AlertCampaign`, `IncidentCluster` | A |
| State | `Incident` lifecycle (7 states) | A |
| Chain of Responsibility | Enrichment pipeline (4 handlers) | A |
| Observer | `EventBusPublisher` + 4 subscribers | A |
| Strategy | `ResponseStrategy` (Aggressive/Balanced/Conservative/Watch) | B |
| Adapter | `VirusTotalAdapter`, `MISPAdapter` | B |
| Decorator | `AuditLog/ApprovalGate/Rollback` decorators | B |
| Proxy | `CachingProxy`, `RateLimitProxy` | B |
| Facade | `IncidentResponseFacade` | B |

## Architecture Styles (4 Total)
- **SOA**: 7 autonomous services
- **MVC**: SOC Dashboard
- **Layered**: Controller → Service → Repository in each service
- **Event-Driven**: RabbitMQ event bus with pub/sub

## Quick Start
```bash
docker-compose up --build
```
Then open http://localhost:3000 for the SOC Dashboard.

## Services & Ports
| Service | Port |
|---------|------|
| Alert Ingestion | 8081 |
| Enrichment & Correlation | 8082 |
| Incident Management | 8083 |
| Response Orchestration | 8084 |
| Threat Intel | 8085 |
| Notification | 8086 |
| Audit | 8087 |
| SOC Dashboard | 3000 |
| RabbitMQ UI | 15672 |
| PostgreSQL | 5432 |
| Redis | 6379 |
