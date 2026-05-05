# SKILL: Spring Boot Exam Management System (SQL Server + SpringDoc OpenAPI)

## Project Identity

| Field        | Value                          |
|--------------|-------------------------------|
| Group        | com.example                   |
| Artifact     | exam                          |
| Package      | com.example.exam              |
| Packaging    | Jar                           |
| Java         | 17                            |
| Spring Boot  | 4.1.0-SNAPSHOT                |
| Build Tool   | Gradle (Groovy)               |
| Database     | Microsoft SQL Server          |
| API Docs     | SpringDoc OpenAPI (Swagger UI)|
| OS/Shell     | Fedora Linux, Fish Shell      |

---

## Domain Model (Tables → Entities)

### 1. `exam_types`
Stores categories of exams (e.g., Midterm, Final, Certification).

```sql
exam_type_id   INT PK IDENTITY
name           NVARCHAR(100) NOT NULL
description    NVARCHAR(255)
created_at     DATETIME2 DEFAULT GETDATE()
```

### 2. `exams`
A specific exam event linked to an exam type.

```sql
exam_id         INT PK IDENTITY
exam_type_id    INT FK → exam_types
title           NVARCHAR(255) NOT NULL
exam_date       DATETIME2
duration_min    INT
status          NVARCHAR(50)   -- SCHEDULED | ONGOING | COMPLETED | CANCELLED
created_at      DATETIME2 DEFAULT GETDATE()
```

### 3. `exam_rooms`
Physical or virtual rooms where exams are held.

```sql
room_id         INT PK IDENTITY
room_name       NVARCHAR(100)
location        NVARCHAR(255)
capacity        INT
```

### 4. `exam_registrations`
Links candidates (students/users) to an exam and room.

```sql
registration_id   INT PK IDENTITY
exam_id           INT FK → exams
room_id           INT FK → exam_rooms
candidate_name    NVARCHAR(255)
candidate_email   NVARCHAR(255)
registered_at     DATETIME2 DEFAULT GETDATE()
status            NVARCHAR(50)  -- REGISTERED | CANCELLED | ABSENT | PRESENT
```

### 5. `exam_results`
Stores the outcome of each registration.

```sql
result_id         INT PK IDENTITY
registration_id   INT FK → exam_registrations
score             DECIMAL(5,2)
grade             NVARCHAR(10)
passed            BIT
remarks           NVARCHAR(500)
graded_at         DATETIME2
```

### 6. `exam_papers`
Question papers or documents associated with an exam.

```sql
paper_id          INT PK IDENTITY
exam_id           INT FK → exams
title             NVARCHAR(255)
file_path         NVARCHAR(500)
uploaded_at       DATETIME2 DEFAULT GETDATE()
```

---

## Project Structure Convention

```
src/main/java/com/example/exam/
├── ExamApplication.java
├── config/
│   └── OpenApiConfig.java
├── controller/
│   ├── ExamTypeController.java
│   ├── ExamController.java
│   ├── ExamRoomController.java
│   ├── ExamRegistrationController.java
│   ├── ExamResultController.java
│   └── ExamPaperController.java
├── dto/
│   ├── request/
│   └── response/
├── entity/
│   ├── ExamType.java
│   ├── Exam.java
│   ├── ExamRoom.java
│   ├── ExamRegistration.java
│   ├── ExamResult.java
│   └── ExamPaper.java
├── repository/
│   └── (one per entity, extends JpaRepository)
├── service/
│   ├── interfaces/
│   └── impl/
└── exception/
    ├── GlobalExceptionHandler.java
    └── ResourceNotFoundException.java
```

---

## Key Dependencies (build.gradle)

```groovy
dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-web'
    implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
    implementation 'org.springframework.boot:spring-boot-starter-validation'
    implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.6'
    runtimeOnly 'com.microsoft.sqlserver:mssql-jdbc'
    compileOnly 'org.projectlombok:lombok'
    annotationProcessor 'org.projectlombok:lombok'
    testImplementation 'org.springframework.boot:spring-boot-starter-test'
}
```

---

## application.properties Template

```properties
# Server
server.port=8080

# SQL Server
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=exam_db;encrypt=false;trustServerCertificate=true
spring.datasource.username=sa
spring.datasource.password=YourPassword
spring.datasource.driver-class-name=com.microsoft.sqlserver.jdbc.SQLServerDriver

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.SQLServerDialect
spring.jpa.properties.hibernate.format_sql=true

# SpringDoc OpenAPI
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.operationsSorter=method
```

---

## REST Endpoint Conventions

| Entity              | Base Path               |
|---------------------|-------------------------|
| ExamType            | /api/v1/exam-types      |
| Exam                | /api/v1/exams           |
| ExamRoom            | /api/v1/exam-rooms      |
| ExamRegistration    | /api/v1/registrations   |
| ExamResult          | /api/v1/results         |
| ExamPaper           | /api/v1/exam-papers     |

Standard CRUD verbs for each:

| Method | Path         | Action         |
|--------|--------------|----------------|
| GET    | /            | getAll         |
| GET    | /{id}        | getById        |
| POST   | /            | create         |
| PUT    | /{id}        | update         |
| DELETE | /{id}        | delete         |

---

## Coding Rules

1. **Always use DTOs** — never expose entities directly in API responses.
2. **Use `@Valid`** on all `@RequestBody` parameters.
3. **Global exception handling** via `@RestControllerAdvice`.
4. **Use `ResponseEntity<ApiResponse<T>>`** as a standard wrapper.
5. **Swagger annotations** (`@Operation`, `@Tag`, `@ApiResponse`) on all controllers.
6. **Lombok** (`@Data`, `@Builder`, `@NoArgsConstructor`, `@AllArgsConstructor`) on all entities and DTOs.
7. **Never use `ddl-auto=create-drop`** in production — use `update` or `validate`.

---

## Standard API Response Wrapper

```java
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private LocalDateTime timestamp = LocalDateTime.now();
}
```

---

## Fish Shell Useful Commands

```fish
# Build
./gradlew build

# Run
./gradlew bootRun

# Clean build
./gradlew clean build

# Test
./gradlew test

# Check dependencies
./gradlew dependencies
```

---

## Swagger UI Access

After running the application:
- Swagger UI → http://localhost:8080/swagger-ui.html
- OpenAPI JSON → http://localhost:8080/api-docs

---

## Common Pitfalls

| Problem | Fix |
|---------|-----|
| SQL Server connection refused | Make sure SQL Server is running and port 1433 is open |
| SSL handshake error | Add `encrypt=false;trustServerCertificate=true` to JDBC URL |
| SpringDoc 404 | Ensure `springdoc-openapi-starter-webmvc-ui` (not the old `springfox`) is used |
| Circular JSON | Use `@JsonIgnore` on back-references in bidirectional relationships |
| Hibernate dialect error | Use `org.hibernate.dialect.SQLServerDialect` explicitly |