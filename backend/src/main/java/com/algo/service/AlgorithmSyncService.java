package com.algo.service;

import com.algo.base.Algorithm;
import com.algo.entity.AlgorithmEntity;
import com.algo.repository.AlgorithmRepository;
import com.algo.utils.IO;
import jakarta.annotation.PostConstruct;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/// # AlgorithmSyncService
///
/// Service responsable de la synchronisation des algorithmes disponibles avec la base de données.
@Service
public class AlgorithmSyncService {

    private final AlgorithmRepository repository;
    private final List<Algorithm> algorithms;

    public AlgorithmSyncService(AlgorithmRepository repository, List<Algorithm> algorithms) {
        this.repository = repository;
        this.algorithms = algorithms;
    }

    /// Synchronise les algorithmes au démarrage de l'application.
    @PostConstruct
    @Transactional
    public void syncAlgorithms() {
        for (var algo : algorithms) {
            try {
                var json = "{\"id\":\"" + escapeJson(algo.getId())
                    + "\",\"name\":\"" + escapeJson(algo.getName())
                    + "\",\"description\":\"" + escapeJson(algo.getDescription())
                    + "\",\"category\":\"" + escapeJson(algo.getCategory())
                    + "\",\"implementationClass\":\"" + escapeJson(algo.getClass().getName())
                    + "\"}";

                var entity = repository.findById(algo.getId())
                    .orElseGet(AlgorithmEntity::new);
                entity.setId(algo.getId());
                entity.setName(algo.getName());
                entity.setDescription(algo.getDescription());
                entity.setCategory(algo.getCategory());
                entity.setPseudoCode(algo.getPseudoCode());
                entity.setMermaid(algo.getMermaid());
                entity.setComplexityTime(algo.getComplexityTime());
                entity.setComplexitySpace(algo.getComplexitySpace());
                entity.setFullJson(json);
                repository.save(entity);
            } catch (Exception e) {
                IO.println("Erreur lors de la synchronisation de l'algorithme " + algo.getId() + " : " + e.getMessage());
            }
        }
        IO.println("Synchronisation de " + algorithms.size() + " algorithmes terminée.");
    }

    private String escapeJson(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
