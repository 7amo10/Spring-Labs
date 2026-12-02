# Week 13 Lab: Full-Spectrum Spring Boot Unit Testing, TDD, Mockito, Database & REST Integration Testing

## Overview
This laboratory module implements an enterprise-grade automated testing pyramid for the **ApexAcademy Academic Ledger & Grading Engine** using **Spring Boot 4, JUnit 5, Mockito, H2 Embedded Database, and Spring MockMvc**. It demonstrates end-to-end verification across every architectural tier—from isolated unit assertions and Red-Green-Refactor TDD to Mockito test doubles, `ReflectionTestUtils`, SQL-seeded database integration, Thymeleaf MVC view testing, and RESTful JSON API verification.

---

## Multi-Layer Testing Architecture

```
+-----------------------------------------------------------------------------------+
| Layer 4: Web & REST API Verification (MockMvc)                                    |
| - AcademicLedgerRestControllerTest: GET/POST/DELETE JSON, ObjectMapper, jsonPath  |
| - GlobalLedgerExceptionHandler: @RestControllerAdvice 404 / 400 JSON verification |
| - AcademicPortalMvcControllerTest: Thymeleaf ModelAndViewAssert checks            |
+-----------------------------------------------------------------------------------+
                                       ^
                                       |
+-----------------------------------------------------------------------------------+
| Layer 3: Embedded Database Integration (H2 + Spring TestContext)                  |
| - AcademicLedgerServiceIntegrationTest: @TestPropertySource, JdbcTemplate         |
| - Declarative @SqlGroup / @SqlConfig multi-script seeding + @Transactional        |
+-----------------------------------------------------------------------------------+
                                       ^
                                       |
+-----------------------------------------------------------------------------------+
| Layer 2: Isolated Service Unit Testing & Reflection (Mockito + Spring Test Utils) |
| - AcademicLedgerServiceMockTest: @Mock, @Spy, @InjectMocks, when/doThrow, verify  |
| - SpringContextAndReflectionTest: @SpringBootTest, @Value, Prototype vs Singleton |
| - ReflectionTestUtils: getField, setField, invokeMethod on LegacyTranscriptFormatter |
+-----------------------------------------------------------------------------------+
                                       ^
                                       |
+-----------------------------------------------------------------------------------+
| Layer 1: Pure Unit, TDD & Conditional Execution (JUnit 5)                         |
| - AcademicStandingCalculatorTest: Lifecycle hooks, assertAll, assertThrows,       |
|   assertTimeoutPreemptively, @ParameterizedTest (@CsvSource & @CsvFileSource)     |
| - ConditionalExecutionTest: @Disabled, @EnabledOnOs, env & system property guards |
+-----------------------------------------------------------------------------------+
```

---

## Key Technical Objectives

1. **JUnit 5 Core Assertions, Lifecycle & Conditional Execution (Phase 1):**
   * Full lifecycle orchestration (`@BeforeAll`, `@AfterAll`, `@BeforeEach`, `@AfterEach`) and deterministic ordering via `@TestMethodOrder(MethodOrderer.OrderAnnotation.class)`.
   * Comprehensive assertion coverage: `assertEquals`, `assertNotEquals`, `assertNull`, `assertNotNull`, `assertSame`, `assertNotSame`, `assertTrue`, `assertFalse`, `assertArrayEquals`, `assertIterableEquals`, `assertLinesMatch`, `assertThrows`, `assertDoesNotThrow`, `assertTimeoutPreemptively`, and grouped `assertAll()`.
   * Conditional test filtering using `@Disabled`, `@EnabledOnOs`, `@EnabledIfEnvironmentVariable`, and `@EnabledIfSystemProperty`.
2. **Test-Driven Development (TDD) & Parameterized Testing (Phase 2):**
   * Standing evaluation engine (`AcademicStandingCalculator.evaluateStanding`) engineered through strict *Red → Green → Refactor* cycles.
   * Data-driven test scaling via `@ParameterizedTest` backed by inline `@CsvSource` and external `@CsvFileSource("/standing-test-data.csv")`.
3. **Spring TestContext, Mockito Doubles & Reflection Utilities (Phase 3):**
   * Container bootstrapping via `@SpringBootTest`, `@Value` property injection, and `ApplicationContext.getBean()` prototype scope verification (`Scholar`).
   * Service-tier isolation using `@ExtendWith(MockitoExtension.class)`, `@Mock`, `@Spy`, `@InjectMocks`, `when().thenReturn()`, `doThrow()`, and `verify(..., times(1))`.
   * Inspecting and invoking private legacy fields/methods via `ReflectionTestUtils` (`getField`, `setField`, `invokeMethod`).
4. **Database Integration, MVC Views & REST API Testing (Phase 4):**
   * Embedded H2 persistence testing via `@TestPropertySource`, `JdbcTemplate` setup/cleanup, `@SqlGroup`/`@SqlConfig`, and `@Transactional` rollback guarantees.
   * Spring MVC Thymeleaf view and model verification using `MockMvc` and `ModelAndViewAssert`.
   * Full REST API JSON lifecycle testing (`GET`, `POST`, `DELETE`) with `@AutoConfigureMockMvc`, `ObjectMapper`, `jsonPath()`, and `@RestControllerAdvice` 404 error assertions.

---

## Component Architecture

* **Domain & Utilities (`com.spring.lab.testing.util`):**
  * `AcademicStandingCalculator`: Core arithmetic, average rounding, credit-hour validation, and TDD standing rules.
  * `LegacyTranscriptFormatter`: Legacy formatter containing private state and private helper method for `ReflectionTestUtils`.
* **Entities & DTOs (`com.spring.lab.testing.entity`, `dto`):**
  * `Scholar` (`@Scope("prototype")`), `AssessmentScore`, `CalculusScore`, `PhysicsScore`, `LiteratureScore`, `SubjectBreakdown`, `ScholarTranscriptResponse`.
* **Repositories (`com.spring.lab.testing.repository`):**
  * `ScholarRepository`, `CalculusScoreRepository`, `PhysicsScoreRepository`, `LiteratureScoreRepository`.
* **Service & Exception Handling (`com.spring.lab.testing.service`, `exception`):**
  * `AcademicLedgerService`: Scholar registration, cascading deletion, score recording, and transcript assembly.
  * `GlobalLedgerExceptionHandler`: `@RestControllerAdvice` returning structured 404 and 400 JSON error payloads.
* **Controllers (`com.spring.lab.testing.controller`):**
  * `AcademicLedgerRestController` (`/api/v1/ledger/**`) and `AcademicPortalMvcController` (`/portal/**`).

---

## Running the Automated Tests

Execute the complete 7-suite test harness from the repository root:

```bash
mvn -f Spring-Labs/Week-13-Spring-Boot-Unit-Testing-TDD-Mockito-REST/pom.xml clean test
```

Expected output: **47 tests run, 0 failures, 0 errors, 4 conditional skips (`BUILD SUCCESS`)**.
