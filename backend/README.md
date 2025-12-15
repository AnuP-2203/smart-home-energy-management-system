# Backend — Smart Home Energy Management System

This folder contains the Java Spring Boot backend scaffold.

Stack & defaults:

- Java 17
- Maven
- Spring Boot (Web, Data JPA, Validation)
- Lombok (optional), H2 (in-memory) for development

Run (from repo root):

```bash
# Build
mvn clean package

# Run in dev
mvn spring-boot:run

# Or run the jar
java -jar target/*.jar
```

Health-check endpoint:

- GET `/api/health` returns `{ "status": "UP" }`

Configuration: see `src/main/resources/application.properties`.
