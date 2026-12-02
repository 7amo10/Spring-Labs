package com.spring.lab.testing;

import com.spring.lab.testing.dto.ScholarTranscriptResponse;
import com.spring.lab.testing.entity.CalculusScore;
import com.spring.lab.testing.entity.LiteratureScore;
import com.spring.lab.testing.entity.PhysicsScore;
import com.spring.lab.testing.entity.Scholar;
import com.spring.lab.testing.repository.CalculusScoreRepository;
import com.spring.lab.testing.repository.LiteratureScoreRepository;
import com.spring.lab.testing.repository.PhysicsScoreRepository;
import com.spring.lab.testing.repository.ScholarRepository;
import com.spring.lab.testing.service.AcademicLedgerService;
import com.spring.lab.testing.util.AcademicStandingCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Phase 3: Pure Mockito Unit Tests (@Mock, @InjectMocks, Verify & Stubbing)")
class AcademicLedgerServiceMockTest {

    @Mock
    private ScholarRepository scholarRepository;

    @Mock
    private CalculusScoreRepository calculusScoreRepository;

    @Mock
    private PhysicsScoreRepository physicsScoreRepository;

    @Mock
    private LiteratureScoreRepository literatureScoreRepository;

    @Spy
    private AcademicStandingCalculator standingCalculator = new AcademicStandingCalculator();

    @InjectMocks
    private AcademicLedgerService ledgerService;

    private Scholar sampleScholar;

    @BeforeEach
    void setup() {
        sampleScholar = new Scholar("Elena", "Rostova", "elena.rostova@apexacademy.edu", 2026);
        sampleScholar.setId(10);
    }

    @Test
    @DisplayName("Stub repository findById and score repositories to assemble transcript")
    void testGetScholarTranscriptWithMocks() {
        when(scholarRepository.findById(10)).thenReturn(Optional.of(sampleScholar));
        when(calculusScoreRepository.findByScholarId(10)).thenReturn(List.of(new CalculusScore(10, 95.0)));
        when(physicsScoreRepository.findByScholarId(10)).thenReturn(List.of(new PhysicsScore(10, 90.0)));
        when(literatureScoreRepository.findByScholarId(10)).thenReturn(List.of(new LiteratureScore(10, 85.0)));

        ScholarTranscriptResponse response = ledgerService.getScholarTranscript(10);

        assertNotNull(response);
        assertEquals("Elena", response.getFirstName());
        assertEquals(90.0, response.getSubjectBreakdown().getOverallAverage());
        assertEquals("SUMMA_CUM_LAUDE", response.getSubjectBreakdown().getAcademicStanding());

        verify(scholarRepository, times(1)).findById(10);
        verify(calculusScoreRepository, times(1)).findByScholarId(10);
        verify(physicsScoreRepository, times(1)).findByScholarId(10);
        verify(literatureScoreRepository, times(1)).findByScholarId(10);
    }

    @Test
    @DisplayName("Verify registerScholar invokes repository.save exactly once")
    void testRegisterScholarCallsSaveOnce() {
        when(scholarRepository.save(any(Scholar.class))).thenReturn(sampleScholar);

        Scholar saved = ledgerService.registerScholar("Elena", "Rostova", "elena.rostova@apexacademy.edu", 2026);

        assertNotNull(saved);
        assertEquals(10, saved.getId());
        verify(scholarRepository, times(1)).save(any(Scholar.class));
    }

    @Test
    @DisplayName("Verify doThrow exception stubbing when repository fails")
    void testRepositoryFailureStubbing() {
        doThrow(new RuntimeException("Simulated DB connection timeout"))
                .when(scholarRepository).deleteById(10);
        when(scholarRepository.findById(10)).thenReturn(Optional.of(sampleScholar));

        RuntimeException ex = assertThrows(RuntimeException.class, () -> ledgerService.removeScholar(10));
        assertTrue(ex.getMessage().contains("Simulated DB connection timeout"));
    }
}
