# 🎯 Quick Reference - UML Diagrams

## 🚀 Generate Diagrams in 3 Steps

### **Step 1: Open PlantUML File**
```
File: SDA-Pro-Architecture.puml
Location: Project Root
```

### **Step 2: Install Extension (if needed)**
```
VS Code → Extensions → Search "PlantUML"
Install: PlantUML by jebjs
```

### **Step 3: Preview**
```
Open SDA-Pro-Architecture.puml
Press: Alt + D
Export: Right-click → Export
```

---

## 📊 Diagram Overview

Your system has **5 design patterns** visible in UML:

```
┌────────────────────────────────────────────────────┐
│  ALERT INGESTION (Factory Pattern)                 │
│  AlertService → AlertNormalizerFactory             │
│                  ├→ SplunkNormalizer               │
│                  ├→ CrowdStrikeNormalizer          │
│                  └→ FirewallNormalizer             │
└────────────────────────────────────────────────────┘
                          ↓
┌────────────────────────────────────────────────────┐
│  ENRICHMENT (Chain of Responsibility)              │
│  EnrichmentService → Pipeline → Handler Chain      │
│                      Dedup → GeoIP → TI → Class.   │
└────────────────────────────────────────────────────┘
                          ↓
┌────────────────────────────────────────────────────┐
│  INCIDENT MANAGEMENT (State Pattern)               │
│  IncidentService manages:                          │
│  NEW → TRIAGE → CONTAIN → ERADICATE → RECOVER      │
└────────────────────────────────────────────────────┘
                          ↓
┌────────────────────────────────────────────────────┐
│  RESPONSE (Strategy Pattern)                       │
│  ResponseService selects:                          │
│  ├→ AggressiveContainmentStrategy (CRITICAL)       │
│  ├→ BalancedResponseStrategy (HIGH)                │
│  └→ WatchAndWaitStrategy (LOW)                     │
└────────────────────────────────────────────────────┘
                          ↓
┌────────────────────────────────────────────────────┐
│  THREAT INTEL (Adapter + Proxy Pattern)            │
│  ThreatIntelService → CachingProxy → Adapters      │
│                       ├→ VirusTotalAdapter         │
│                       └→ MISPAdapter               │
└────────────────────────────────────────────────────┘
```

---

## 📋 Relationship Types in UML

### **Symbols You'll See:**

| Symbol | Meaning | Example |
|--------|---------|---------|
| `→` | Uses/Dependency | Service → Factory |
| `═►` | Inheritance | Child ═► Parent |
| `..►` | Implementation | Class ..► Interface |
| `◇` | Composition | Service ◇ Handler |
| `⬥` | Aggregation | Service ⬥ Component |

---

## 🎯 Enterprise Architect Steps

### **Import Java Code:**
1. **File → Import → Code (Java)**
2. **Select Folder:** Project Root
3. **Check Options:**
   - ✅ Parse relationships
   - ✅ Parse composition
   - ✅ Parse inheritance

### **Generate Diagram:**
1. **Analyze → Create Diagram → Class**
2. **Select Classes** to include
3. **Right-click → Arrange**
4. **Export → Image**

---

## 📁 Files to Use

### **For PlantUML:**
- `SDA-Pro-Architecture.puml` - Complete architecture diagram

### **For Enterprise Architect:**
- Any Java file in `services/` will work
- Start with `IncidentService.java` for State pattern
- Or `ResponseService.java` for Strategy pattern

### **For Reference:**
- `UML_GENERATION_GUIDE.md` - Complete guide
- `DIAGRAM_FIX_SUMMARY.md` - What was fixed

---

## ✅ Verification Checklist

- [ ] All services import their dependencies
- [ ] Fields are explicitly declared
- [ ] Relationships are documented in javadoc
- [ ] PlantUML file shows all 5 patterns
- [ ] EA imports without errors
- [ ] Diagrams show relationship arrows

---

## 🔧 Troubleshooting

| Problem | Solution |
|---------|----------|
| No relationships shown | Check EA settings for "Parse relationships" |
| PlantUML won't preview | Install extension, press Alt+D |
| EA import fails | Ensure Java 11+ is installed |
| Can't find files | Check project root directory |

---

## 💡 Pro Tips

1. **Start with PlantUML** - quickest way to see relationships
2. **Filter by pattern** - focus on one service at a time
3. **Export early** - save diagrams as PNG before presentation
4. **Use colors** - PlantUML uses color coding by package

---

## 🎓 Pattern Breakdown

### **1️⃣ Factory Method**
- **File:** `AlertService.java`
- **Creates:** Different normalizers per source

### **2️⃣ Chain of Responsibility**
- **File:** `EnrichmentService.java`
- **Chains:** 4 handlers process sequentially

### **3️⃣ State Pattern**
- **File:** `IncidentService.java`
- **States:** 6 incident lifecycle states

### **4️⃣ Strategy Pattern**
- **File:** `ResponseService.java`
- **Strategies:** 3 response levels

### **5️⃣ Adapter + Proxy**
- **File:** `ThreatIntelService.java`
- **Adapts:** External threat intel APIs
- **Caches:** Via proxy for performance

---

## 📞 Quick Links

- 📖 **Full Guide:** `UML_GENERATION_GUIDE.md`
- 🎯 **What Changed:** `DIAGRAM_FIX_SUMMARY.md`
- 📊 **Diagram File:** `SDA-Pro-Architecture.puml`
- 🚀 **This File:** `DIAGRAM_QUICK_REF.md`

---

**Everything is ready! Generate diagrams now! 🚀**
