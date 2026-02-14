package com.algo.repository;



import com.algo.entity.ExecutionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/// # ExecutionLogRepository
///
/// Accès aux logs d'exécution persistés.
@Repository
public interface ExecutionLogRepository extends JpaRepository<ExecutionLog, Long> {
}
