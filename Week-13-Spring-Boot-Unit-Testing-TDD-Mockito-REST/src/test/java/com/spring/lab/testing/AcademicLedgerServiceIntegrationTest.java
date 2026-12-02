package com.spring.lab.testing;

import com.spring.lab.testing.dto.ScholarTranscriptResponse;
import com.spring.lab.testing.entity.Scholar;
import com.spring.lab.testing.repository.CalculusScoreRepository;
import com.spring.lab.testing.repository.LiteratureScoreRepository;
import com.spring.lab.testing.repository.PhysicsScoreRepository;
import com.spring.lab.testing.repository.ScholarRepository;
import com.spring.lab.testing.service.AcademicLedgerService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;
import org.springframework.test.context.jdbc.SqlGroup;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestPropertySource("/application-test.properties")
@SpringBootTest
@Transactional
@DisplayName("Phase 4: H2 Database Integration Tests (JdbcTemplate, @Sql, @SqlGroup & @Transactional)")
class AcademicLedgerServiceIntegrationTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private AcademicLedgerService ledgerService;

    @Autowired
    private ScholarRepository scholarRepository;

    @Autowired
    private CalculusScoreRepository calculusScoreRepository;

    @Autowired
    private PhysicsScoreRepository physicsScoreRepository;

    @Autowired
    private LiteratureScoreRepository literatureScoreRepository;

    @Value("${sql.script.create.scholar}")
    private String sqlAddScholar;

    @Value("${sql.script.create.calculus}")
    private String sqlAddCalculus;

    @Value("${sql.script.create.physics}")
    private String sqlAddPhysics;

    @Value("${sql.script.create.literature}")
    private String sqlAddLiterature;

    @Value("${sql.script.delete.scholar}")
    private String sqlDeleteScholar;

    @Value("${sql.script.delete.calculus}")
    private String sqlDeleteCalculus;

    @Value("${sql.script.delete.physics}")
    private String sqlDeletePhysics;

    @Value("${sql.script.delete.literature}")
    private String sqlDeleteLiterature;

    @BeforeEach
    void seedDatabase() {
        jdbcTemplate.execute(sqlAddScholar);
        jdbcTemplate.execute(sqlAddCalculus);
        jdbcTemplate.execute(sqlAddPhysics);
        jdbcTemplate.execute(sqlAddLiterature);
    }

    @AfterEach
    void cleanupDatabase() {
        jdbcTemplate.execute(sqlDeleteCalculus);
        jdbcTemplate.execute(sqlDeletePhysics);
        jdbcTemplate.execute(sqlDeleteLiterature);
        jdbcTemplate.execute(sqlDeleteScholar);
    }

    @Test
    @DisplayName("Verify scholar creation and JPA lookup by email")
    void testRegisterAndFindScholar() {
        ledgerService.registerScholar("Liam", "Chen", "liam.chen@apexacademy.edu", 2026);
        Scholar found = scholarRepository.findByEmail("liam.chen@apexacademy.edu").orElse(null);

        assertNotNull(found);
        assertEquals("Liam Chen", found.getFullName());
    }

    @Test
    @DisplayName("Verify recording valid and invalid scores across subjects")
    void testRecordScoresAndBoundaries() {
        assertTrue(ledgerService.recordScore(88.0, 100, "calculus"));
        assertTrue(ledgerService.recordScore(91.5, 100, "physics"));
        assertTrue(ledgerService.recordScore(84.0, 100, "literature"));

        assertFalse(ledgerService.recordScore(105.0, 100, "calculus"), "Score > 100 must be rejected");
        assertFalse(ledgerService.recordScore(80.0, 100, "astronomy"), "Unknown subject must be rejected");

        assertEquals(2, calculusScoreRepository.findByScholarId(100).size());
        assertEquals(2, physicsScoreRepository.findByScholarId(100).size());
        assertEquals(2, literatureScoreRepository.findByScholarId(100).size());
    }

    @Test
    @DisplayName("Verify cascading scholar removal deletes associated scores")
    void testRemoveScholarDeletesScores() {
        assertTrue(ledgerService.scholarExists(100));
        ledgerService.removeScholar(100);

        assertFalse(ledgerService.scholarExists(100));
        assertTrue(calculusScoreRepository.findByScholarId(100).isEmpty());
        assertTrue(physicsScoreRepository.findByScholarId(100).isEmpty());
        assertTrue(literatureScoreRepository.findByScholarId(100).isEmpty());
    }

    @Test
    @SqlGroup({
            @Sql(scripts = "/sql/seed-scholars.sql", config = @SqlConfig(commentPrefix = "`")),
            @Sql(scripts = "/sql/seed-scores.sql")
    })
    @DisplayName("Verify @SqlGroup and @SqlConfig multi-script seeding")
    void testSqlGroupSeeding() {
        ScholarTranscriptResponse transcript = ledgerService.getScholarTranscript(200);
        assertNotNull(transcript);
        assertEquals("Marcus", transcript.getFirstName());
        assertEquals(91.67, transcript.getSubjectBreakdown().getOverallAverage());
        assertEquals("HONORS", transcript.getSubjectBreakdown().getAcademicStanding());

        List<ScholarTranscriptResponse> fullLedger = ledgerService.getFullLedger();
        assertTrue(fullLedger.size() >= 3);
    }
}
