package com.spring.lab.testing.repository;

import com.spring.lab.testing.entity.LiteratureScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LiteratureScoreRepository extends JpaRepository<LiteratureScore, Integer> {
    List<LiteratureScore> findByScholarId(Integer scholarId);
    void deleteByScholarId(Integer scholarId);
}
