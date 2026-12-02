package com.spring.lab.testing;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.ModelAndViewAssert;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.ModelAndView;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@TestPropertySource("/application-test.properties")
@AutoConfigureMockMvc
@SpringBootTest
@Transactional
@DisplayName("Phase 4: Spring MVC Portal Testing (MockMvc & ModelAndViewAssert)")
class AcademicPortalMvcControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Value("${sql.script.create.scholar}")
    private String sqlAddScholar;

    @Value("${sql.script.delete.scholar}")
    private String sqlDeleteScholar;

    @BeforeEach
    void setup() {
        jdbcTemplate.execute(sqlAddScholar);
    }

    @AfterEach
    void cleanup() {
        jdbcTemplate.execute(sqlDeleteScholar);
    }

    @Test
    @DisplayName("GET /portal/ledger should return ledger-index view with scholars model attribute")
    void testViewLedgerMvcPage() throws Exception {
        MvcResult result = mockMvc.perform(get("/portal/ledger"))
                .andExpect(status().isOk())
                .andReturn();

        ModelAndView mav = result.getModelAndView();
        ModelAndViewAssert.assertViewName(mav, "ledger-index");
        ModelAndViewAssert.assertModelAttributeAvailable(mav, "scholars");
    }

    @Test
    @DisplayName("POST /portal/scholars should register scholar and return ledger-index view")
    void testRegisterScholarFromPortal() throws Exception {
        MvcResult result = mockMvc.perform(post("/portal/scholars")
                        .param("firstName", "Aria")
                        .param("lastName", "Montgomery")
                        .param("email", "aria.m@apexacademy.edu")
                        .param("cohortYear", "2026"))
                .andExpect(status().isOk())
                .andReturn();

        ModelAndView mav = result.getModelAndView();
        ModelAndViewAssert.assertViewName(mav, "ledger-index");
        ModelAndViewAssert.assertModelAttributeAvailable(mav, "scholars");
    }

    @Test
    @DisplayName("GET /portal/scholars/999 should render ledger-error view when scholar missing")
    void testMissingScholarRendersErrorView() throws Exception {
        MvcResult result = mockMvc.perform(get("/portal/scholars/999"))
                .andExpect(status().isOk())
                .andReturn();

        ModelAndView mav = result.getModelAndView();
        ModelAndViewAssert.assertViewName(mav, "ledger-error");
    }
}
