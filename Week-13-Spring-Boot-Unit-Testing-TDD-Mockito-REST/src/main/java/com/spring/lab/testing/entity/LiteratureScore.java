package com.spring.lab.testing.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "literature_scores")
public class LiteratureScore implements AssessmentScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "scholar_id", nullable = false)
    private Integer scholarId;

    @Column(name = "score", nullable = false)
    private double score;

    public LiteratureScore() {
    }

    public LiteratureScore(Integer scholarId, double score) {
        this.scholarId = scholarId;
        this.score = score;
    }

    @Override
    public Integer getId() {
        return id;
    }

    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public Integer getScholarId() {
        return scholarId;
    }

    @Override
    public void setScholarId(Integer scholarId) {
        this.scholarId = scholarId;
    }

    @Override
    public double getScore() {
        return score;
    }

    @Override
    public void setScore(double score) {
        this.score = score;
    }
}
