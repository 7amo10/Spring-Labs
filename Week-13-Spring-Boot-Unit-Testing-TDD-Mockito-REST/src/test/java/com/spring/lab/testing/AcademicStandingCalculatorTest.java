package com.spring.lab.testing;

import com.spring.lab.testing.util.AcademicStandingCalculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Phase 1 & 2: JUnit 5 Assertions, Lifecycle, TDD & Parameterized Tests")
class AcademicStandingCalculatorTest {

    private AcademicStandingCalculator calculator;

    @BeforeAll
    static void initSuite() {
        // Executed once before all tests in this suite
    }

    @AfterAll
    static void tearDownSuite() {
        // Executed once after all tests in this suite
    }

    @BeforeEach
    void setupEach() {
        calculator = new AcademicStandingCalculator();
    }

    @AfterEach
    void cleanupEach() {
        calculator = null;
    }

    @Test
    @Order(1)
    @DisplayName("Equals and Not Equals assertions")
    void testEqualsAndNotEquals() {
        assertEquals(185.5, calculator.addScores(92.0, 93.5), "92.0 + 93.5 must equal 185.5");
        assertNotEquals(200.0, calculator.addScores(92.0, 93.5), "Sum must not equal 200.0");
        assertEquals(270.0, calculator.multiplyScore(90.0, 3.0), "90.0 * 3.0 must equal 270.0");
    }

    @Test
    @Order(2)
    @DisplayName("Null and Not Null assertions")
    void testNullAndNotNull() {
        assertNull(calculator.checkNull(null), "Null input should return null");
        assertNotNull(calculator.checkNull("ApexAcademy"), "Non-null input should not be null");
    }

    @Test
    @Order(3)
    @DisplayName("Same and Not Same object identity assertions")
    void testSameAndNotSame() {
        String externalString = new String("ApexAcademy");
        assertSame(calculator.getInstitutionTitle(), calculator.getInstitutionAlias(),
                "Title and alias must reference the same String instance");
        assertNotSame(externalString, calculator.getInstitutionTitle(),
                "Explicitly constructed String must not share reference identity");
    }

    @Test
    @Order(4)
    @DisplayName("True and False boolean assertions")
    void testTrueAndFalse() {
        assertTrue(calculator.isPassingScore(78.5, 70.0), "78.5 should pass threshold 70.0");
        assertFalse(calculator.isPassingScore(64.0, 70.0), "64.0 should fail threshold 70.0");
    }

    @Test
    @Order(5)
    @DisplayName("Array, Iterable and Lines Match assertions")
    void testCollectionsAndArrays() {
        String[] expectedCodes = {"CALC", "PHYS", "LIT"};
        List<String> expectedCohorts = List.of("Fall-2025", "Spring-2026", "Summer-2026");

        assertAll("Grouped Collection Assertions",
                () -> assertArrayEquals(expectedCodes, calculator.getCoreSubjectCodes(), "Subject codes must match"),
                () -> assertIterableEquals(expectedCohorts, calculator.getCohortLabels(), "Cohort labels must match"),
                () -> assertLinesMatch(expectedCohorts, calculator.getCohortLabels(), "Line patterns must match")
        );
    }

    @Test
    @Order(6)
    @DisplayName("Throws and Does Not Throw exception assertions")
    void testThrowsAndDoesNotThrow() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> calculator.validateCreditHours(0),
                "Zero credit hours must throw IllegalArgumentException");
        assertTrue(ex.getMessage().contains("positive"));

        assertDoesNotThrow(() -> calculator.validateCreditHours(3),
                "Positive credit hours must not throw");
    }

    @Test
    @Order(7)
    @DisplayName("Preemptive Timeout assertion")
    void testTimeoutPreemptively() {
        assertTimeoutPreemptively(Duration.ofSeconds(2),
                () -> calculator.simulateCalculationDelay(),
                "Calculation delay must finish well within 2 seconds");
    }

    @ParameterizedTest(name = "Inline CSV: score={0} => standing={1}")
    @CsvSource({
            "95, SUMMA_CUM_LAUDE",
            "87, HONORS",
            "72, GOOD_STANDING",
            "55, PROBATION",
            "35, ACADEMIC_HOLD"
    })
    @Order(8)
    @DisplayName("TDD Standing Evaluation via Inline CsvSource")
    void testStandingInlineCsv(int score, String expectedStanding) {
        assertEquals(expectedStanding, AcademicStandingCalculator.evaluateStanding(score));
    }

    @ParameterizedTest(name = "External CSV File: score={0} => standing={1}")
    @CsvFileSource(resources = "/standing-test-data.csv")
    @Order(9)
    @DisplayName("TDD Standing Evaluation via External CsvFileSource")
    void testStandingCsvFile(int score, String expectedStanding) {
        assertEquals(expectedStanding, AcademicStandingCalculator.evaluateStanding(score));
    }
}
