# Spring Boot & Spring Ecosystem Learning Labs

Repository containing practical implementation labs, enterprise architecture experiments, and hands-on exercises developed during my study of Spring Boot 3/4, Spring Framework 6/7, and Hibernate.

## Repository Structure

* **Week-01-Spring-Boot-Overview**: Spring Boot bootstrapping, autoconfiguration internals, Spring Boot DevTools reload cycles, production telemetry via Actuator, and environment property bindings.
* **Week-02-Spring-Core-IoC-DI**: Spring Core Inversion of Control (IoC), dependency injection styles, component scanning, qualifiers, bean scopes, lifecycle hooks, and Java configuration.
* **Week-03-Hibernate-JPA-CRUD**: Relational data persistence with Jakarta Persistence and Hibernate, DAO layer architecture, transaction management, and JPQL queries.
* **Week-04-REST-API-Architecture**: RESTful web services with Spring MVC, DTO mapping, multi-tier architecture, and global exception handling pipelines.
* **Week-05-Spring-Data-JPA-REST**: Dynamic repository proxy generation with Spring Data JPA, derived query methods, hypermedia APIs via Spring Data REST, and OpenAPI/Swagger documentation.
* **Week-06-Spring-Security-REST**: Stateless REST security filter chains, HTTP Basic authentication, BCrypt password hashing, and role-based access control (RBAC).
* **Week-07-Spring-MVC-Validation**: Server-side rendering with Spring MVC and Thymeleaf, form model data binding, and Jakarta Bean Validation with custom constraint validators.
* **Week-08-FullStack-MVC-CRUD-Auth**: Full-stack MVC CRUD applications, Post-Redirect-Get (PRG) patterns, form-based authentication, CSRF protection, and role-based UI conditional rendering.
* **Week-09-Advanced-JPA-Mappings**: Complex relational topologies (1:1, 1:N unidirectional/bidirectional, M:N), cascading lifecycle operations, and query optimization eliminating N+1 select traps.
* **Week-10-AOP-Production-Observability**: Aspect-Oriented Programming (AOP), pointcut expressions, advice types, aspect precedence ordering, and cross-cutting audit and performance telemetry.
* **Week-11-Enterprise-Banking-Security-Perimeter**: Enterprise banking security architecture, custom AuthenticationProvider with business rules, DelegatingPasswordEncoder, CompromisedPasswordChecker, deferred CSRF token cookie pipeline, authentication event listeners, custom 401/403 handlers, and audit filter telemetry.
* **Week-12-Stateless-JWT-Method-Security-OAuth2-Resource-Server**: Stateless security architecture with JSON Web Tokens (JWT), custom filter pipeline ordering (`RequestValidationFilter`, `JwtTokenValidatorFilter`, `JwtTokenGeneratorFilter`, `AuthoritiesLoggingAfterFilter`), declarative method-level security with SpEL expressions (`@PreAuthorize`, `@PostAuthorize`, `@PreFilter`, `@PostFilter`), and federated enterprise identity integration via OAuth2 Resource Server and custom `KeycloakRoleConverter`.
* **Week-13-Spring-Boot-Unit-Testing-TDD-Mockito-REST**: Full-spectrum automated testing suite for the ApexAcademy Academic Ledger, covering JUnit 5 assertions and lifecycle hooks, conditional execution, Test-Driven Development (TDD) with parameterized CSV matrices, Spring Boot TestContext prototype scope verification, Mockito test doubles (`@Mock`, `@InjectMocks`, `@Spy`), `ReflectionTestUtils`, H2 database integration (`JdbcTemplate`, `@Sql`, `@SqlGroup`, `@Transactional`), Spring MVC `ModelAndViewAssert`, and REST API JSON verification (`MockMvc`, `ObjectMapper`, `jsonPath`, `@RestControllerAdvice`).

## Technical Environment

* Java 21 LTS
* Spring Boot 3.3+ / 4.x
* Spring Framework 6.x / 7.x
* Hibernate ORM 6.x
* Apache Maven
