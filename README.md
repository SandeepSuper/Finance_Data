# Finance Data Processing and Access Control Backend

This is a complete Spring Boot backend system built for the Finance Dashboard internship assignment.

## Features
- **User & Role Management**: `ADMIN`, `ANALYST`, `VIEWER` roles with JWT-based Authentication.
- **Financial Records**: Full CRUD APIs with filtering by type, category, and date parameters. (Pagination enabled via `@Pageable`).
- **Dashboard APIs**: Advanced JPA queries for analytical summaries, net balance, income/expense calculation, and monthly trends.
- **Security**: Robust Role-Based Access Control (RBAC) securely locked down at the Controller-level via `@PreAuthorize`.
- **Architecture**: Mature Layered Architecture featuring DTO isolation (preventing exposure of Entities), separate Controller/Service/Repository layers, and centralized error handling with `@ControllerAdvice`.
- **Database**: Spring Data JPA wrapped over an H2 In-Memory DB. This provides a zero-configuration experience that is effortless for an evaluator to configure and grade locally.

## Setup and Running

1. **Requirements**: Java 17+ and Maven must be installed.
2. **Build**: 
   ```bash
   mvn clean package
   ```
3. **Run**:
   ```bash
   mvn spring-boot:run
   ```
   Or execute the target Jar file directly:
   ```bash
   java -jar target/finance-0.0.1-SNAPSHOT.jar
   ```

## Initial Data Seed
When the application first boots, `DataInitializer.java` auto-populates mock system data for seamless initial testing without needing to manually post resources.

### Pre-configured Users:
- **Admin**: `admin@fin.com` / `admin123`
- **Analyst**: `analyst@fin.com` / `analyst123`
- **Viewer**: `viewer@fin.com` / `viewer123`

### H2 Database Console
Access the internal H2 persistence console on demand:
- **URL**: `http://localhost:8081/h2-console`
- **JDBC URL**: `jdbc:h2:mem:financedb`
- **User**: `sa`
- **Password**: `password`

## Interactive API Documentation (Swagger/OpenAPI)
Swagger UI is configured automatically via `springdoc-openapi` taking advantage of Spring Boot 3 configurations out-of-the-box.

Once the service is active, navigate to:
**http://localhost:8081/swagger-ui.html**

*Note: Invoke the `/api/auth/login` endpoint through Swagger to retrieve your Bearer Token. Then, click the green "Authorize" button globally injected at the top of the interface, inserting your token to subsequently test protected endpoints natively from the browser.*
