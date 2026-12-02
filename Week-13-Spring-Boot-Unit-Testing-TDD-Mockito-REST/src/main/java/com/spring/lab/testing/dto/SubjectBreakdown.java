package com.spring.lab.testing.dto;

import com.spring.lab.testing.entity.AssessmentScore;

import java.util.ArrayList;
import java.util.List;

public class SubjectBreakdown {

    private List<AssessmentScore> calculusScores = new ArrayList<>();
    private List<AssessmentScore> physicsScores = new ArrayList<>();
    private List<AssessmentScore> literatureScores = new ArrayList<>();
    private double overallAverage;
    private String academicStanding;

    public SubjectBreakdown() {
    }

    public List<AssessmentScore> getCalculusScores() {
        return calculusScores;
    }

    public void setCalculusScores(List<AssessmentScore> calculusScores) {
        this.calculusScores = calculusScores;
    }

    public List<AssessmentScore> getPhysicsScores() {
        return physicsScores;
    }

    public void setPhysicsScores(List<AssessmentScore> physicsScores) {
        this.physicsScores = physicsScores;
    }

    public List<AssessmentScore> getLiteratureScores() {
        return literatureScores;
    }

    public void setLiteratureScores(List<AssessmentScore> literatureScores) {
        this.literatureScores = literatureScores;
    }

    public double getOverallAverage() {
        return overallAverage;
    }

    public void setOverallAverage(double overallAverage) {
        this.overallAverage = overallAverage;
    }

    public String getAcademicStanding() {
        return academicStanding;
    }

    public void setAcademicStanding(String academicStanding) {
        this.academicStanding = academicStanding;
    }
}
