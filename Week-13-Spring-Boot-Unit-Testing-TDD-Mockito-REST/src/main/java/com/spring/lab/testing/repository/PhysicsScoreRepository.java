package com.spring.lab.testing.repository;

import com.spring.lab.testing.entity.PhysicsScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhysicsScoreRepository extends JpaRepository<PhysicsScore, Integer> {
    List<PhysicsScore> findByScholarId(Integer scholarId);
    void deleteByScholarId(Integer scholarId);
}
