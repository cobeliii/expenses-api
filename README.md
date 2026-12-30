# Expenses API

A RESTful API for tracking and managing personal or team expenses. It supports creating, retrieving, filtering, partially updating, and deleting expenses, backed by PostgreSQL with input validation and consistent JSON error responses.

## Features

- Full CRUD operations for expenses (`GET`, `POST`, `PATCH`, `DELETE`)
- Filter expenses by reimbursement status (`?reimbursed=true|false`)
- Partial updates via `PATCH` (only non-null fields are modified)
- Request validation using Jakarta Bean Validation (`@NotBlank`, `@NotNull`, `@DecimalMin`)
- Global exception handling returning structured JSON error payloads (`400 Bad Request`, `404 Not Found`)

## Tech Stack & Tools

- **Java 21** (including Java `record` DTOs)
- **Spring Boot 3.4.1**
- **Spring Web** (REST controllers & HTTP handling)
- **Spring Data JPA / Hibernate** (ORM & derived query methods)
- **Jakarta Bean Validation** (request payload validation)
- **PostgreSQL** (relational database)
- **Maven** (build & dependency management)

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/expenses` | List all expenses (optional `?reimbursed=true\|false` filter) |
| `GET` | `/api/expenses/{id}` | Get a single expense by ID |
| `POST` | `/api/expenses` | Create a new expense (`201 Created`) |
| `PATCH` | `/api/expenses/{id}` | Partially update an existing expense (`200 OK`) |
| `DELETE` | `/api/expenses/{id}` | Delete an expense by ID (`204 No Content`) |
