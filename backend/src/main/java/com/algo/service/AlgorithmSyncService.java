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
            String json = String.format(
                "{\"id\":\"%s\", \"name\":\"%s\", \"category\":\"%s\"}",
                algo.getId(), algo.getName(), algo.getCategory()
            );

            var entity = new AlgorithmEntity(
                algo.getId(),
                algo.getName(),
                algo.getDescription(),
                algo.getCategory(),
                json
            );
            repository.save(entity);
        }
        IO.println("Synchronisation de " + algorithms.size() + " algorithmes terminée.");
    }
}
