# Git Branching Strategy (GitFlow)

## Branch Structure
```
main          ← production-stable releases (tag: v0.1.0, v0.2.0)
  └── develop ← integration branch; merge here before main

Feature branches (one per person per feature):
  feature/A-alert-ingestion-singleton
  feature/A-composite-state
  feature/A-enrichment-pipeline
  feature/A-observer-eventbus
  feature/B-threat-intel-proxy-adapter
  feature/B-response-facade-strategy
  feature/B-decorator-actions
  feature/B-dashboard-mvc
  feature/shared-event-schemas   ← both work on this together
```

## Daily Workflow
```bash
# Start a new feature
git checkout develop
git pull origin develop
git checkout -b feature/A-your-feature-name

# Work, commit often
git add .
git commit -m "feat(alert-ingestion): add Singleton IngestionConfigManager"

# When done, merge back to develop
git checkout develop
git merge --no-ff feature/A-your-feature-name
git push origin develop
```

## Commit Message Format
```
feat(service-name): short description
fix(service-name): what was fixed
docs(adr): add ADR-003
test(incident-management): add state machine unit tests
```
