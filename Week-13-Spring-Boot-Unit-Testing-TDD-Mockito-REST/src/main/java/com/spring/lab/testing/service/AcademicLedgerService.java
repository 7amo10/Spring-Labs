package com.spring.lab.testing.service;

import com.spring.lab.testing.dto.ScholarTranscriptResponse;
import com.spring.lab.testing.dto.SubjectBreakdown;
import com.spring.lab.testing.entity.*;
import com.spring.lab.testing.repository.CalculusScoreRepository;
import com.spring.lab.testing.repository.LiteratureScoreRepository;
import com.spring.lab.testing.repository.PhysicsScoreRepository;
import com.spring.lab.testing.repository.ScholarRepository;
import com.spring.lab.testing.util.AcademicStandingCalculator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AcademicLedgerService {

    private final ScholarRepository scholarRepository;
    private final CalculusScoreRepository calculusScoreRepository;
    private final PhysicsScoreRepository physicsScoreRepository;
    private final LiteratureScoreRepository literatureScoreRepository;
    private final AcademicStandingCalculator standingCalculator;

    public AcademicLedgerService(ScholarRepository scholarRepository,
                                 CalculusScoreRepository calculusScoreRepository,
                                 PhysicsScoreRepository physicsScoreRepository,
                                 LiteratureScoreRepository literatureScoreRepository,
                                 AcademicStandingCalculator standingCalculator) {
        this.scholarRepository = scholarRepository;
        this.calculusScoreRepository = calculusScoreRepository;
        this.physicsScoreRepository = physicsScoreRepository;
        this.literatureScoreRepository = literatureScoreRepository;
        this.standingCalculator = standingCalculator;
    }

    public Scholar registerScholar(String firstName, String lastName, String email, int cohortYear) {
        Scholar scholar = new Scholar(firstName, lastName, email, cohortYear);
        return scholarRepository.save(scholar);
    }

    @Transactional(readOnly = true)
    public boolean scholarExists(Integer id) {
        return id != null && scholarRepository.findById(id).isPresent();
    }

    public void removeScholar(Integer id) {
        if (scholarExists(id)) {
            calculusScoreRepository.deleteByScholarId(id);
            physicsScoreRepository.deleteByScholarId(id);
            literatureScoreRepository.deleteByScholarId(id);
            scholarRepository.deleteById(id);
        }
    }

    public boolean recordScore(double score, Integer scholarId, String subject) {
        if (!scholarExists(scholarId) || score < 0.0 || score > 100.0 || subject == null) {
            return false;
        }
        switch (subject.toLowerCase()) {
            case "calculus" -> {
                calculusScoreRepository.save(new CalculusScore(scholarId, score));
                return true;
            }
            case "physics" -> {
                physicsScoreRepository.save(new PhysicsScore(scholarId, score));
                return true;
            }
            case "literature" -> {
                literatureScoreRepository.save(new LiteratureScore(scholarId, score));
                return true;
            }
            default -> {
                return false;
            }
        }
    }

    public Integer removeScore(Integer scoreId, String subject) {
        if (scoreId == null || subject == null) {
            return 0;
        }
        switch (subject.toLowerCase()) {
            case "calculus" -> {
                Optional<CalculusScore> found = calculusScoreRepository.findById(scoreId);
                if (found.isEmpty()) return 0;
                Integer scholarId = found.get().getScholarId();
                calculusScoreRepository.deleteById(scoreId);
                return scholarId;
            }
            case "physics" -> {
                Optional<PhysicsScore> found = physicsScoreRepository.findById(scoreId);
                if (found.isEmpty()) return 0;
                Integer scholarId = found.get().getScholarId();
                physicsScoreRepository.deleteById(scoreId);
                return scholarId;
            }
            case "literature" -> {
                Optional<LiteratureScore> found = literatureScoreRepository.findById(scoreId);
                if (found.isEmpty()) return 0;
                Integer scholarId = found.get().getScholarId();
                literatureScoreRepository.deleteById(scoreId);
                return scholarId;
            }
            default -> {
                return 0;
            }
        }
    }

    @Transactional(readOnly = true)
    public ScholarTranscriptResponse getScholarTranscript(Integer scholarId) {
        Optional<Scholar> scholarOpt = scholarRepository.findById(scholarId);
        if (scholarOpt.isEmpty()) {
            return null;
        }
        Scholar scholar = scholarOpt.get();

        List<AssessmentScore> calcList = new ArrayList<>(calculusScoreRepository.findByScholarId(scholarId));
        List<AssessmentScore> physList = new ArrayList<>(physicsScoreRepository.findByScholarId(scholarId));
        List<AssessmentScore> litList = new ArrayList<>(literatureScoreRepository.findByScholarId(scholarId));

        List<Double> allNumeric = new ArrayList<>();
        calcList.forEach(s -> allNumeric.add(s.getScore()));
        physList.forEach(s -> allNumeric.add(s.getScore()));
        litList.forEach(s -> allNumeric.add(s.getScore()));

        double average = standingCalculator.calculateAverage(allNumeric);
        String standing = AcademicStandingCalculator.evaluateStanding((int) Math.round(average));

        SubjectBreakdown breakdown = new SubjectBreakdown();
        breakdown.setCalculusScores(calcList);
        breakdown.setPhysicsScores(physList);
        breakdown.setLiteratureScores(litList);
        breakdown.setOverallAverage(average);
        breakdown.setAcademicStanding(standing);

        return new ScholarTranscriptResponse(
                scholar.getId(),
                scholar.getFirstName(),
                scholar.getLastName(),
                scholar.getEmail(),
                scholar.getCohortYear(),
                breakdown
        );
    }

    @Transactional(readOnly = true)
    public List<ScholarTranscriptResponse> getFullLedger() {
        List<Scholar> scholars = scholarRepository.findAll();
        List<ScholarTranscriptResponse> ledger = new ArrayList<>();
        for (Scholar s : scholars) {
            ledger.add(getScholarTranscript(s.getId()));
        }
        return ledger;
    }
}
