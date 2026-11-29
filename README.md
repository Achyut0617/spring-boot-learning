# spring-boot-learning
A consolidated repository containing my Spring Boot learning projects, hands-on exercises, and microservices applications.

Each project is a standalone Maven app in its own folder, merged here with its full commit history.

| Folder | Project | Stack | Database | Original repo |
|---|---|---|---|---|
| [`backend/`](backend) | Multivendor platform (admin / vendor / customer portals) | Spring Boot 3.2.5, Java 17, Docker | PostgreSQL | [backend](https://github.com/Achyut0617/backend) |
| [`finance/`](finance) | Finance app with JWT register/login | Spring Boot 3.5, Java 21 | MySQL | [finance](https://github.com/Achyut0617/finance) |
| [`vendorsystem/`](vendorsystem) | Vendor Management System (onboarding, suppliers, procurement) | Spring Boot 3.5, Java 21, Spring Security, Thymeleaf | PostgreSQL | [vendorsystem](https://github.com/Achyut0617/vendorsystem) |

## Run a project
```
cd finance          # or vendorsystem
./mvnw spring-boot:run
```
`backend/` has no Maven wrapper: use `mvn spring-boot:run`, or `docker build -t backend backend/`.

Set database settings in each project's `src/main/resources/application.properties`
(or as environment variables) before running.

## Secrets come from environment variables
No passwords or keys are stored in this repo. Set these before running:

| Project | Variables |
|---|---|
| `backend/` | `DB_PASSWORD` (Supabase/PostgreSQL), `JWT_SECRET` (at least 64 characters) |
| `finance/` | `DB_PASSWORD` (MySQL) |
| `vendorsystem/` | `DB_PASSWORD` if you enable one of the PostgreSQL blocks in `application.properties` |

PowerShell: `$env:DB_PASSWORD = "..."` · Docker: `docker run -e DB_PASSWORD=... -e JWT_SECRET=... backend`
