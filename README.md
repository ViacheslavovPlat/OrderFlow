# OrderFlow

OrderFlow is a work-in-progress backend for recording customer orders. The service reads product prices from the catalog, calculates a total and records a unit price on each order line. This lets a historical order retain its original prices when the catalog changes.

## Branches

- **main** contains the domain model, repositories, order services, DTOs, facade scaffolding and PostgreSQL integration tests. Compose currently starts only the database.
- **feature/security** adds the experimental Spring Security configuration, user lookup and the order endpoint that depends on the authenticated principal. Login, token validation and access rules are unfinished. Keep this branch local to a development environment with synthetic data.

The frontend, full three-container setup and end-to-end ordering flow are still in development.

## Run locally

Use JDK 21, Docker Compose and the included Maven wrapper. From the project root in PowerShell, create a local configuration on the first run.

~~~powershell
Copy-Item .env.example .env
~~~

Set a unique local POSTGRES_PASSWORD in the ignored .env file. The example uses 127.0.0.1:8081 on the host and port 5432 inside the database container. If you change POSTGRES_PORT, update POSTGRES_URL to match. Use a disposable development database because Hibernate can update the schema on startup.

~~~powershell
docker compose up -d --wait db
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
~~~

On Linux or macOS, use cp and ./mvnw. Run from the repository root so Spring can load the local environment file. The application starts on port 8080 by default. Stop it with Ctrl+C, then stop the database with the following command.

~~~powershell
docker compose down
~~~

The named volume retains database contents. PostgreSQL uses the initial database credentials only when initializing an empty data directory.

## Checks

OrderRepositoryTest uses a real PostgreSQL database. It covers saving an order, looking it up after clearing the persistence context and handling a missing ID. OrderFlowApplicationTests checks application context startup. These tests do not establish that order creation is atomic or that authentication works.

## Data model

A client can have multiple orders. Each order item references one order and one product. The composite key combines their identifiers, so an order can contain only one line per product. The line holds the quantity and unit price.
