# nextstep

## What this is 
NextStep helps developers moving into AI decide what to learn next: a skill assessment, a personal roadmap and a weekly next step.

I'm building it while making that move myself.

## Prerequisites
- JDK 25
- Git
- Docker with Compose v2 (`docker compose version` should print v2.x)

## Run the local stack

### Build
```bash
./backend/gradlew -p backend build
```
```bash
docker compose up -d
docker compose ps        # wait until every service shows (healthy)
```

| Service  | Address from your machine | Notes |
|----------|---------------------------|-------|
| Postgres | `localhost:5432` | user `postgres`, password `nextstep`, pgvector included |
| Redis    | `localhost:6379` | |
| Kafka    | `localhost:9092` | containers use `kafka:29092` |
| Kafka UI | http://localhost:8080 | |

Stop: `docker compose down` (data is kept in volumes)
Reset all data: `docker compose down -v`
