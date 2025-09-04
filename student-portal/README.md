# Student Portal

A Spring Boot application for managing students and courses.

## Structure
- `src/main/java/com/example/studentportal/controller/` - REST API controllers
- `src/main/java/com/example/studentportal/entity/` - JPA entities (Student, Course)
- `src/main/java/com/example/studentportal/repository/` - Spring Data JPA repositories
- `src/main/java/com/example/studentportal/service/` - Business logic
- `src/main/resources/application.properties` - Database configuration
- `src/main/resources/static/` - Static resources (JS, CSS)
- `src/main/resources/templates/` - HTML templates (Thymeleaf)
- `pom.xml` - Maven dependencies

## Getting Started
1. Ensure you have Java 11+ and Maven installed.
2. Run `mvn spring-boot:run` to start the application.
3. Access H2 console at `/h2-console` (default credentials in `application.properties`).

## Next Steps
- Implement entities, repositories, services, and controllers as needed.
- Add frontend resources to `static/` and templates to `templates/`.
