package com.spring.lab.testing;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.spring.lab.testing.entity.Scholar;
import com.spring.lab.testing.repository.ScholarRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@TestPropertySource("/application-test.properties")
@AutoConfigureMockMvc
@SpringBootTest
@Transactional
@DisplayName("Phase 4: REST API Integration Testing (MockMvc, ObjectMapper, JsonPath & @RestControllerAdvice)")
class AcademicLedgerRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ScholarRepository scholarRepository;

    private final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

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
    void setupDatabase() {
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
    @DisplayName("GET /api/v1/ledger/scholars returns seeded JSON array")
    void testListScholarsRest() throws Exception {
        mockMvc.perform(get("/api/v1/ledger/scholars"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].firstName", is("Elena")));
    }

    @Test
    @DisplayName("POST /api/v1/ledger/scholars creates new scholar and returns 201")
    void testRegisterScholarRest() throws Exception {
        Scholar newScholar = new Scholar("Soren", "Lindqvist", "soren.l@apexacademy.edu", 2026);

        mockMvc.perform(post("/api/v1/ledger/scholars")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newScholar)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$", hasSize(2)));

        assertTrue(scholarRepository.existsByEmail("soren.l@apexacademy.edu"));
    }

    @Test
    @DisplayName("GET /api/v1/ledger/scholars/100 returns full transcript with subject scores")
    void testGetScholarTranscriptRest() throws Exception {
        mockMvc.perform(get("/api/v1/ledger/scholars/100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(100)))
                .andExpect(jsonPath("$.email", is("elena.rostova@apexacademy.edu")))
                .andExpect(jsonPath("$.subjectBreakdown.calculusScores", hasSize(1)))
                .andExpect(jsonPath("$.subjectBreakdown.academicStanding", is("HONORS")));
    }

    @Test
    @DisplayName("GET /api/v1/ledger/scholars/999 triggers @RestControllerAdvice 404 JSON error")
    void testGetMissingScholarReturns404Json() throws Exception {
        mockMvc.perform(get("/api/v1/ledger/scholars/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.message", is("Scholar or score record not found for ID: 999")));
    }

    @Test
    @DisplayName("POST /api/v1/ledger/scores adds score and recalculates standing")
    void testRecordScoreRest() throws Exception {
        mockMvc.perform(post("/api/v1/ledger/scores")
                        .param("score", "98.0")
                        .param("subject", "calculus")
                        .param("scholarId", "100"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.subjectBreakdown.calculusScores", hasSize(2)));
    }

    @Test
    @DisplayName("DELETE /api/v1/ledger/scores/100/calculus removes score and updates transcript")
    void testDeleteScoreRest() throws Exception {
        mockMvc.perform(delete("/api/v1/ledger/scores/100/calculus"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.subjectBreakdown.calculusScores", hasSize(0)));
    }

    @Test
    @DisplayName("DELETE /api/v1/ledger/scholars/100 removes scholar and returns empty list")
    void testDeleteScholarRest() throws Exception {
        mockMvc.perform(delete("/api/v1/ledger/scholars/100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));

        assertFalse(scholarRepository.findById(100).isPresent());
    }
}
