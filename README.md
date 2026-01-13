##  Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven

- Update `application.properties`:

properties
spring.datasource.url=jdbc:postgresql://localhost:5432/event_booking
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

steps to run
create Database event_booking
use db credentials
## Run
mvn spring-boot:run
