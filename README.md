# Task Tracker REST API

A simple Task Tracker REST API built with Spring Boot.
Create tasks, list/filter them, update, and delete — backed by PostgreSQL.

## Tech Stack
- Java 17
- Spring Boot (Web, Validation)
- Spring Data JPA (Hibernate)
- PostgreSQL 16
- Docker Compose (local database)
- JUnit 5 + Spring Boot Test
- Testcontainers (integration tests)

## Features
- Create a task
- List all tasks
- Filter tasks by `status` and/or `priority`
- Get a task by id
- Update task details
- Update task status
- Delete a task

## Requirements
- Java 17+
- Docker Desktop (needed for Postgres + Testcontainers)
- Maven Wrapper included (`./mvnw` / `mvnw.cmd`)

## Configuration
Local DB (from `application.yml`):
- DB: `task_tracker`
- User: `task_user`
- Password: `task_pass`

The API runs on port **8081**.

### Swagger UI
- http://localhost:8081/swagger-ui/index.html
- OpenAPI spec: http://localhost:8081/v3/api-docs

## Swagger UI (dev profile)
- http://localhost:8081/swagger-ui/index.html

Run with:
SPRING_PROFILES_ACTIVE=dev

## Run Locally

### 1) Start PostgreSQL (Docker)
```bash
docker compose up -d
