package com.algo.repository;

import com.algo.entity.AlgorithmEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/// # AlgorithmRepository
///
/// Accès aux algorithmes persistés.
@Repository
public interface AlgorithmRepository extends JpaRepository<AlgorithmEntity, String> {
}
