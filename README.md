# Poll & Survey Platform

University project: a web application for creating polls with several questions, inviting participants and viewing individual and aggregated results.

## Features

- Register, log in and delete your own account
- Create polls with several questions of four types: text, yes/no, integer and date
- Invite other users, let them participate, and finish a poll
- Anonymous polls: results are shown without participant names
- Per-poll results and aggregated results
- REST API documented with OpenAPI (Swagger UI)

## Tech stack

| Part | Technology |
| --- | --- |
| Backend | Java 25, Spring Boot (Web MVC, Data JPA, Security with HTTP Basic and BCrypt), springdoc-openapi |
| Database | MariaDB (H2 in-memory for tests) |
| Frontend | React 19, React Router, Vite, Bootstrap 5 |
| Tooling | Maven, Docker Compose |

## Architecture

The backend is layered: controllers (`AppUserController`, `PollController`) call services, which use Spring Data repositories. Requests and responses use DTOs, so the entities (`AppUser`, `Poll`, `Question`, `Participation`, `Answer`) are not exposed directly.

```text
Frontend (React) -> Controllers -> Services -> Repositories -> MariaDB
                         \__ DTOs __/
```

## Run with Docker

```bash
docker compose up --build
```

- Frontend: http://localhost
- Backend API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- Adminer (database viewer): http://localhost:7070

The database password defaults to a local development value. Set `DB_PASSWORD` before starting to use your own.

## Run without Docker

1. Start a MariaDB instance, for example `docker compose -f myproject-backend/db/docker-compose.yml up`.
2. Backend: `cd myproject-backend && mvn spring-boot:run` (needs JDK 25 and Maven).
3. Frontend: `cd myproject-frontend && npm install && npm run dev`.

## Tests

```bash
cd myproject-backend
mvn test
```

The controller tests run against an in-memory H2 database.
