# api--club

Groups, students, sessions and attendance of the poetry memorization club: a REST API with its own PostgreSQL database.

**No name or other personal information about students is stored**, only a short code.

## Run locally

Requires Java 21 and Docker.

```bash
./mvnw spring-boot:test-run
```

This starts a temporary PostgreSQL and loads demo data. Documentation of the routes: http://localhost:8080/swagger-ui.html

## Tests

```bash
./mvnw verify
```

## Configuration

| Variable or property | Role |
|---|---|
| `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` | PostgreSQL connection |
| `app.demo-data.enabled` | Load fictional data into an empty database; development only |

The schema is managed by Flyway: add `src/main/resources/db/migration/V<N>__<description>.sql`, never edit a merged migration.

Branches and versions: [docs/RELEASING.md](docs/RELEASING.md).
