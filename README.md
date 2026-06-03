# SDA-Pro: Security Incident Response & Threat Mitigation Platform

A distributed enterprise-grade Security Operations Center (SOC) platform that automates the complete lifecycle of cybersecurity incidents, from alert ingestion and enrichment to automated response orchestration and compliance auditing.

## Authors

* Ghazanfar Pasha
* Ahmed Tariq

**Course:** Software Design & Architecture
**Submission Date:** June 2026

## Project Overview

SDA-Pro is a Security Incident Response and Threat Mitigation Platform designed to help Security Operations Centers (SOCs) manage large volumes of security alerts efficiently.

The platform automatically ingests alerts from multiple security tools, normalizes and enriches them, correlates related events into incidents, executes automated response actions, and provides analysts with a real-time dashboard for monitoring and investigation.

The project demonstrates the implementation of all **12 Gang of Four (GoF) Design Patterns** and multiple software architecture styles in a real-world cybersecurity domain.

---

## Key Features

### Alert Ingestion & Normalization

* Splunk SIEM integration
* CrowdStrike EDR integration
* Palo Alto Firewall integration
* Factory-based normalization pipeline

### Alert Enrichment Pipeline

* Deduplication
* GeoIP enrichment
* Threat intelligence enrichment
* Severity classification

### Incident Lifecycle Management

Seven-state incident workflow:

```text
New
↓
Under Triage
↓
Containment
↓
Eradication
↓
Recovery
↓
Post-Incident Review
↓
Closed
```

### Automated Response Orchestration

* IP Blocking
* Endpoint Isolation
* User Account Disablement
* File Quarantine
* Analyst Escalation

### Threat Intelligence

* VirusTotal Integration
* MISP Integration
* Redis-backed caching
* API rate-limit protection

### SOC Dashboard

* Real-time alerts
* Incident queue management
* KPI metrics
* Server-Sent Events (SSE)

### Audit & Compliance

* Immutable audit logs
* GDPR reporting support
* SOC2 evidence collection

---

## Architecture Styles Implemented

### Service-Oriented Architecture (SOA)

Independent business services communicating through REST and RabbitMQ.

### Model-View-Controller (MVC)

Frontend dashboard built using MVC principles.

### Layered Architecture

Presentation Layer → Business Layer → Data Access Layer.

### Event-Driven Architecture

Asynchronous communication using RabbitMQ event streams.

---

## Design Patterns Implemented

| Pattern                 | Type       |
| ----------------------- | ---------- |
| Singleton               | Creational |
| Factory Method          | Creational |
| Abstract Factory        | Creational |
| Composite               | Structural |
| State                   | Behavioral |
| Chain of Responsibility | Behavioral |
| Observer                | Behavioral |
| Strategy                | Behavioral |
| Adapter                 | Structural |
| Decorator               | Structural |
| Proxy                   | Structural |
| Facade                  | Structural |

---

## Technology Stack

### Backend

* Java 17
* Spring Boot 3.2

### Frontend

* React

### Database

* PostgreSQL

### Caching

* Redis

### Messaging

* RabbitMQ

### Containerization

* Docker
* Docker Compose

### Testing

* JUnit 5
* Mockito
* Testcontainers
* RestAssured

---

## System Services

| Service                          | Port |
| -------------------------------- | ---- |
| Alert Ingestion Service          | 8081 |
| Enrichment & Correlation Service | 8082 |
| Incident Management Service      | 8083 |
| Response Orchestration Service   | 8084 |
| Threat Intelligence Service      | 8085 |
| Notification Service             | 8086 |
| Audit Service                    | 8087 |
| SOC Dashboard                    | 3000 |

---

## Project Structure

```text
SDA-Pro/
├── alert-ingestion-service/
├── enrichment-correlation-service/
├── incident-management-service/
├── response-orchestration-service/
├── threat-intel-service/
├── notification-service/
├── audit-service/
├── soc-dashboard/
├── docs/
│   └── uml/
├── docker-compose.yml
└── README.md
```

---

## Getting Started

### Prerequisites

* Java 17
* Maven 3.9+
* Docker
* Docker Compose

### Run the System

```bash
docker-compose up --build
```

### Access Dashboard

```text
http://localhost:3000
```

### RabbitMQ Management Console

```text
http://localhost:15672
```

Default credentials:

```text
Username: sdapro
Password: sdapro123
```

---

## UML Documentation

The project includes:

* Component Diagram
* Class Diagram
* Alert Ingestion Sequence Diagram
* Incident Response Sequence Diagram

Generated using PlantUML.

---

## Testing Strategy

* Unit Testing
* Integration Testing
* Contract Testing
* End-to-End Testing

Coverage includes:

* Singleton thread safety
* State transition validation
* Chain of Responsibility execution
* Decorator execution flow
* Service integration testing
* Complete SOC workflow testing

---

## Future Enhancements

* Machine Learning-based threat detection
* SOAR Playbook Engine
* Multi-Tenant Architecture
* Mobile SOC Dashboard
* Additional Threat Intelligence Providers
* Threat Hunting Module

---

## Conclusion

SDA-Pro demonstrates enterprise-level software design and architecture principles through a practical cybersecurity platform. The project successfully integrates 12 Gang of Four design patterns, SOA, MVC, Layered Architecture, and Event-Driven Architecture while providing a real-time security incident response ecosystem suitable for modern Security Operations Centers.
