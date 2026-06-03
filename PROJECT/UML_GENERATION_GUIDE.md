# 📊 UML Diagram Generation Guide

## ✅ What I Fixed

Your Java classes now have **explicit relationship declarations** that Enterprise Architect can properly detect:

### **1. IncidentService** (State Pattern)
```
IncidentService
  ├─ uses: IncidentState (interface)
  └─ manages: NewState, ContainmentState, EradicationState, etc.
```

### **2. ResponseService** (Strategy Pattern)
```
ResponseService
  ├─ uses: ResponseStrategy (interface)
  ├─ implements: AggressiveContainmentStrategy
  ├─ implements: BalancedResponseStrategy
  └─ implements: WatchAndWaitStrategy
```

### **3. EnrichmentService** (Chain of Responsibility)
```
EnrichmentService
  ├─ uses: EnrichmentPipeline
  ├─ uses: EnrichmentHandler (abstract base)
  ├─ implements: DeduplicationHandler
  ├─ implements: GeoIPHandler
  ├─ implements: ThreatIntelHandler
  └─ implements: ClassificationHandler
```

### **4. ThreatIntelService** (Adapter + Proxy)
```
ThreatIntelService
  ├─ adapts: VirusTotalAdapter (ThreatIntelProvider)
  ├─ adapts: MISPAdapter (ThreatIntelProvider)
  └─ uses: CachingProxy
```

### **5. AlertService** (Factory Method)
```
AlertService
  ├─ uses: AlertNormalizerFactory
  ├─ uses: AlertNormalizer (interface)
  ├─ implements: SplunkNormalizer
  ├─ implements: CrowdStrikeNormalizer
  └─ implements: FirewallNormalizer
```

---

## 🚀 Steps to Generate UML with Relationships Visible

### **Method 1: Using Enterprise Architect (RECOMMENDED)**

#### **Step 1: Configure EA Parser**
1. Open **Enterprise Architect**
2. Go to **Settings → Code Engineering → Import**
3. Enable:
   - ✅ "Include public members"
   - ✅ "Parse relationships"
   - ✅ "Parse composition"
   - ✅ "Parse inheritance"
   - ✅ "Parse implementation"

#### **Step 2: Import Project**
1. **File → Import → Code (Java)**
2. Select your project root:
   ```
   C:\Users\ghaza\OneDrive\Desktop\SE6-2\Software Design And Architecture\PROJECT
   ```
3. **Check these folders:**
   - ✅ `services/` (all 7 services)
   - ✅ `shared/` (contracts, events, commons)
   - ✅ `event-bus/`
   - ✅ `middleware/`

#### **Step 3: Generate Diagrams**
- **Class Diagram**: `Analyze → Create Diagram → Class Diagram`
- **Component Diagram**: `Analyze → Create Diagram → Component Diagram`
- **Package Diagram**: Shows services as components

#### **Step 4: View Relationships**
In the generated diagram, you should see:
- **Solid Arrows** = Inheritance/Implementation
- **Dashed Arrows** = Dependencies
- **Filled Diamond** = Composition
- **Empty Diamond** = Aggregation

---

### **Method 2: Using PlantUML (For Quick Preview)**

Create a file `architecture.puml`:

```plantuml
@startuml
!include https://raw.githubusercontent.com/plantuml-stdlib/C4-PlantUML/master/C4_Component.puml

package "SDA-Pro Services" {
  
  [AlertService] --> [AlertNormalizerFactory]
  [AlertNormalizerFactory] --> [AlertNormalizer]
  [AlertService] --> [RabbitTemplate]
  
  [EnrichmentService] --> [EnrichmentPipeline]
  [EnrichmentPipeline] --> [DeduplicationHandler]
  [DeduplicationHandler] --> [GeoIPHandler]
  [GeoIPHandler] --> [ThreatIntelHandler]
  [ThreatIntelHandler] --> [ClassificationHandler]
  
  [ResponseService] --> [ResponseStrategy]
  [ResponseStrategy] <|.. [AggressiveContainmentStrategy]
  [ResponseStrategy] <|.. [BalancedResponseStrategy]
  [ResponseStrategy] <|.. [WatchAndWaitStrategy]
  
  [IncidentService] --> [IncidentState]
  [IncidentState] <|.. [NewState]
  [IncidentState] <|.. [ContainmentState]
  [IncidentState] <|.. [EradicationState]
  
  [ThreatIntelService] --> [VirusTotalAdapter]
  [ThreatIntelService] --> [MISPAdapter]
  [ThreatIntelService] --> [CachingProxy]
  [VirusTotalAdapter] .|> [ThreatIntelProvider]
  [MISPAdapter] .|> [ThreatIntelProvider]
}
@enduml
```

---

### **Method 3: Using VS Code with PlantUML Extension**

1. **Install Extension**: `PlantUML` by jebbs
2. Create `architecture.puml` in project root
3. Preview with **Alt+D**
4. Export as PNG/SVG

---

## 📌 Key Classes to Diagram

### **Recommended Diagram Focuses:**

#### **Diagram 1: State Pattern (Incident Lifecycle)**
```
Focus: services/incident-management-service/src/main/java/com/sdapro/
Classes: IncidentService, IncidentState, NewState, ContainmentState, 
         EradicationState, RecoveryState, ClosedState
```

#### **Diagram 2: Strategy Pattern (Response Selection)**
```
Focus: services/response-orchestration-service/src/main/java/com/sdapro/
Classes: ResponseService, ResponseStrategy, AggressiveContainmentStrategy,
         BalancedResponseStrategy, WatchAndWaitStrategy
```

#### **Diagram 3: Chain of Responsibility (Enrichment)**
```
Focus: services/enrichment-correlation-service/src/main/java/com/sdapro/
Classes: EnrichmentService, EnrichmentPipeline, EnrichmentHandler,
         DeduplicationHandler, GeoIPHandler, ThreatIntelHandler, ClassificationHandler
```

#### **Diagram 4: Adapter + Proxy (Threat Intelligence)**
```
Focus: services/threat-intel-service/src/main/java/com/sdapro/
Classes: ThreatIntelService, ThreatIntelProvider, VirusTotalAdapter,
         MISPAdapter, CachingProxy
```

#### **Diagram 5: Factory Pattern (Alert Normalization)**
```
Focus: services/alert-ingestion-service/src/main/java/com/sdapro/
Classes: AlertService, AlertNormalizerFactory, AlertNormalizer,
         SplunkNormalizer, CrowdStrikeNormalizer, FirewallNormalizer
```

---

## 🎯 What Relationships EA Should Now Detect

### **For Each Service:**

| Service | Pattern | Relationships |
|---------|---------|---|
| **Alert Ingestion** | Factory Method | AlertService → AlertNormalizerFactory → AlertNormalizer (impl) |
| **Enrichment** | Chain of Responsibility | EnrichmentService → Pipeline → Handler Chain |
| **Incident Management** | State | IncidentService → IncidentState (impl) |
| **Response Orchestration** | Strategy | ResponseService → ResponseStrategy (impl) |
| **Threat Intelligence** | Adapter + Proxy | ThreatIntelService → Adapters → CachingProxy |
| **Notification** | Observer | NotificationService → DomainEvents |
| **Audit** | Observer | AuditService → DomainEvents |

---

## ✨ Troubleshooting: Still No Relationships?

If EA still shows only boxes without relationships:

### **Check 1: File Parsing**
```bash
# Verify files are being read
- Check that imports are present in generated classes
- Look for explicit field declarations
```

### **Check 2: EA Configuration**
- Go to **Settings → Code Engineering → Import**
- Ensure "Parse relationships" is enabled
- Try re-importing with "Clear before import"

### **Check 3: Rebuild Diagrams**
1. Right-click diagram → **Recreate from Model**
2. Or delete and re-import

### **Check 4: Use Command Line**
```bash
# Use EA CLI if available
"Program Files\Sparx Systems\EA\EA.exe" -import "path\to\java" -package "Root"
```

---

## 📸 Expected Diagram Output

After proper EA configuration, you should see:

```
┌─────────────────────────────────────────┐
│        AlertService                     │
│  ┌─────────────────────────────────┐    │
│  │ - normalizerFactory             │    │
│  │ - alertRepository               │    │
│  └─────────────────────────────────┘    │
│              ↓                           │
│  ┌──────────────────────────────┐       │
│  │ AlertNormalizerFactory       │       │
│  │ (uses <<interface>>)          │       │
│  └──────────────────────────────┘       │
│         ↙         ↙         ↙           │
│   Splunk    CrowdStrike   Firewall      │
│ Normalizer   Normalizer   Normalizer    │
└─────────────────────────────────────────┘
```

---

## 🎓 Additional Resources

- **UML Relationships Guide**: `docs/adr/ADR-001.md`
- **Architecture Decision Records**: `docs/adr/`
- **Design Patterns Used**: See class comments with `PATTERN:` tag

---

## ✅ Verify Your Setup

Run this to confirm all enhanced files exist:
```bash
# Verify enhanced service files
ls -la services/*/src/main/java/com/sdapro/services/*Service.java

# Expected output: 7 service files with updated relationships
```

All **Service.java files have been updated with explicit relationships!** 🎉
