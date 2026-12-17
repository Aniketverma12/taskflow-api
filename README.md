# TaskFlow API

A RESTful Task Management API built using **Java, Spring Boot, Spring Data JPA, PostgreSQL, and Spring Security**.

TaskFlow API provides secure task management with CRUD operations, pagination, searching, filtering, role-based authorization, and API documentation.

## Features

- Complete Task CRUD operations
- RESTful API architecture
- PostgreSQL database integration
- Spring Data JPA and Hibernate
- Spring Security with HTTP Basic Authentication
- BCrypt password encoding
- Role-Based Access Control (USER and ADMIN)
- Pagination and sorting
- Search and filtering by title and status
- Request validation
- Global exception handling
- Swagger / OpenAPI documentation
- Automated unit and integration tests

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming Language |
| Spring Boot 4.2.0 | Backend Framework |
| Spring Web | REST APIs |
| Spring Data JPA | Database Operations |
| Hibernate | ORM |
| PostgreSQL | Database |
| Spring Security | Authentication and Authorization |
| BCrypt | Password Encoding |
| Maven | Build Management |
| Swagger / OpenAPI | API Documentation |
| JUnit 5 | Testing |
| Mockito | Mock Testing |
| Git & GitHub | Version Control |

## API Endpoints

Base URL: `/api/v1`

| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | `/home` | Home endpoint | Public |
| GET | `/tasks` | Get all tasks | USER, ADMIN |
| GET | `/tasks/{id}` | Get task by ID | USER, ADMIN |
| POST | `/tasks` | Create a task | ADMIN |
| PUT | `/tasks/{id}` | Update a task | ADMIN |
| DELETE | `/tasks/{id}` | Delete a task | ADMIN |

The task listing API supports pagination, sorting, searching, and filtering.

## Task Status

Supported task statuses:

- PENDING
- IN_PROGRESS
- COMPLETED

## Database Configuration

Create a PostgreSQL database:

```sql
CREATE DATABASE taskflow_db;
```

Configure the following environment variables:

```powershell
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "YOUR_DATABASE_PASSWORD"

$env:TASKFLOW_USER = "taskflow"
$env:TASKFLOW_USER_PASSWORD = "YOUR_USER_PASSWORD"

$env:TASKFLOW_ADMIN = "admin"
$env:TASKFLOW_ADMIN_PASSWORD = "YOUR_ADMIN_PASSWORD"
```

Use your own credentials. Never commit passwords or secrets to GitHub.

## Run Locally

Clone the repository:

```bash
git clone https://github.com/Aniketverma12/taskflow-api.git
```

Navigate into the project:

```bash
cd taskflow-api
```

Run the application on Windows:

```powershell
$env:ComSpec = "$env:SystemRoot\System32\cmd.exe"
cmd.exe /c "call mvnw.cmd spring-boot:run"
```

Application URL:

`http://localhost:8080`

## Swagger API Documentation

After starting the application, open:

`http://localhost:8080/swagger-ui/index.html`

Use the **Authorize** button to authenticate.

## Run Tests

Execute:

```powershell
$env:ComSpec = "$env:SystemRoot\System32\cmd.exe"
cmd.exe /c "call mvnw.cmd clean verify"
```

### Test Results

- Controller Tests: 7 passed
- Service Tests: 9 passed
- Application Context Test: 1 passed
- Total: 17 tests passed
- Failures: 0

## Project Structure

```text
taskflow-api/
│
├── src/
│   ├── main/
│   │   ├── java/com/taskflow/api/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── mapper/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── TaskFlowApiApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/com/taskflow/api/
│
├── .gitignore
├── pom.xml
├── mvnw
└── mvnw.cmd
```

## Author

**Aniket Verma**

GitHub: [Aniketverma12](https://github.com/Aniketverma12)

Project: [TaskFlow API](https://github.com/Aniketverma12/taskflow-api)
