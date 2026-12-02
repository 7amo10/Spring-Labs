package com.spring.lab.testing;

import com.spring.lab.testing.entity.Scholar;
import com.spring.lab.testing.util.AcademicStandingCalculator;
import com.spring.lab.testing.util.LegacyTranscriptFormatter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = AcademicLedgerApplication.class)
@DisplayName("Phase 3: Spring Boot TestContext, Prototype Scope & ReflectionTestUtils")
class SpringContextAndReflectionTest {

    @Value("${info.app.name}")
    private String appName;

    @Value("${info.app.version}")
    private String appVersion;

    @Autowired
    private Scholar injectedScholar;

    @Autowired
    private AcademicStandingCalculator standingCalculator;

    @Autowired
    private LegacyTranscriptFormatter legacyFormatter;

    @Autowired
    private ApplicationContext applicationContext;

    @BeforeEach
    void initScholar() {
        injectedScholar.setFirstName("Clara");
        injectedScholar.setLastName("Oswald");
        injectedScholar.setEmail("clara.oswald@apexacademy.edu");
    }

    @Test
    @DisplayName("Verify @Value externalized properties and @Autowired bean calculations")
    void testSpringPropertiesAndCalculations() {
        assertAll("Spring Context Assertions",
                () -> assertEquals("ApexAcademy Ledger", appName),
                () -> assertEquals("1.0.0", appVersion),
                () -> assertEquals(88.31, standingCalculator.calculateAverage(List.of(100.0, 85.0, 76.50, 91.75)))
        );
    }

    @Test
    @DisplayName("Verify prototype scope creates distinct Scholar instances via ApplicationContext")
    void testPrototypeBeanScopeIsolation() {
        Scholar secondScholar = applicationContext.getBean("scholarPrototype", Scholar.class);
        secondScholar.setFirstName("Arthur");
        secondScholar.setLastName("Pendelton");

        assertNotSame(injectedScholar, secondScholar, "Prototype beans must not share object identity");
        assertNotEquals(injectedScholar.getFirstName(), secondScholar.getFirstName());
    }

    @Test
    @DisplayName("Verify ReflectionTestUtils getField, setField and invokeMethod on private members")
    void testReflectionTestUtilsOnPrivateMembers() {
        // 1. Read private field
        String initialPrefix = (String) ReflectionTestUtils.getField(legacyFormatter, "institutionalPrefix");
        assertEquals("APEX-LEGACY", initialPrefix);

        // 2. Override private field
        ReflectionTestUtils.setField(legacyFormatter, "institutionalPrefix", "APEX-2026");

        // 3. Invoke private method
        String formattedCode = ReflectionTestUtils.invokeMethod(
                legacyFormatter,
                "formatInternalCode",
                "clara.oswald@apexacademy.edu",
                2026
        );

        assertEquals("APEX-2026-2026-CLARA.OSWALD", formattedCode);

        // Restore original state
        ReflectionTestUtils.setField(legacyFormatter, "institutionalPrefix", "APEX-LEGACY");
    }
}
