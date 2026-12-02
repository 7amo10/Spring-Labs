package com.spring.lab.testing.repository;

import com.spring.lab.testing.entity.CalculusScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CalculusScoreRepository extends JpaRepository<CalculusScore, Integer> {
    List<CalculusScore> findByScholarId(Integer scholarId);
    void deleteByScholarId(Integer scholarId);
}
