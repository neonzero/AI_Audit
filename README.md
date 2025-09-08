# risk-service

## Run locally
- Start Postgres (or use Testcontainers)
- Run:
```bash
./gradlew bootRun -Dspring.profiles.active=local
```

## Build Docker image
```bash
docker build -t risk-service:latest .
```

## Helm install
```bash
helm install risk-service helm/risk-service
```
