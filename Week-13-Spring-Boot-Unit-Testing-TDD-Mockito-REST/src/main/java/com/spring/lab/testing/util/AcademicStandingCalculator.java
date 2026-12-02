package com.spring.lab.testing.util;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Component
public class AcademicStandingCalculator {

    private final String institutionTitle = "ApexAcademy";
    private final String institutionAlias = institutionTitle;

    public String getInstitutionTitle() {
        return institutionTitle;
    }

    public String getInstitutionAlias() {
        return institutionAlias;
    }

    public double addScores(double first, double second) {
        return first + second;
    }

    public double multiplyScore(double score, double weight) {
        return score * weight;
    }

    public boolean isPassingScore(double score, double threshold) {
        return score >= threshold;
    }

    public Object checkNull(Object obj) {
        return obj;
    }

    public String[] getCoreSubjectCodes() {
        return new String[]{"CALC", "PHYS", "LIT"};
    }

    public List<String> getCohortLabels() {
        return List.of("Fall-2025", "Spring-2026", "Summer-2026");
    }

    public void validateCreditHours(int credits) {
        if (credits <= 0) {
            throw new IllegalArgumentException("Credit hours must be positive, got: " + credits);
        }
    }

    public void simulateCalculationDelay() throws InterruptedException {
        Thread.sleep(150);
    }

    public double calculateAverage(List<Double> scores) {
        if (scores == null || scores.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Double s : scores) {
            if (s != null) {
                sum += s;
            }
        }
        double avg = sum / scores.size();
        return BigDecimal.valueOf(avg).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /**
     * TDD-driven standing classification:
     * - >= 90 and divisible by 5 -> SUMMA_CUM_LAUDE
     * - >= 85 -> HONORS
     * - >= 70 -> GOOD_STANDING
     * - >= 50 -> PROBATION
     * - < 50 -> ACADEMIC_HOLD
     */
    public static String evaluateStanding(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }
        if (score >= 90 && score % 5 == 0) {
            return "SUMMA_CUM_LAUDE";
        }
        if (score >= 85) {
            return "HONORS";
        }
        if (score >= 70) {
            return "GOOD_STANDING";
        }
        if (score >= 50) {
            return "PROBATION";
        }
        return "ACADEMIC_HOLD";
    }
}
