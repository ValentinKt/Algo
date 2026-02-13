package com.algo.service;

import com.algo.base.Algorithm;
import com.algo.entity.AlgorithmEntity;
import com.algo.repository.AlgorithmRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AlgorithmSyncService {

    private final AlgorithmRepository repository;
    private final List<Algorithm> algorithms;

    public AlgorithmSyncService(AlgorithmRepository repository, List<Algorithm> algorithms) {
        this.repository = repository;
        this.algorithms = algorithms;
    }

    @PostConstruct
    @Transactional
    public void syncAlgorithms() {
        for (Algorithm algo : algorithms) {
            AlgorithmEntity entity = new AlgorithmEntity(
                algo.getId(),
                algo.getName(),
                algo.getDescription(),
                algo.getCategory()
            );
            repository.save(entity);
        }
        System.out.println("Synchronisation de " + algorithms.size() + " algorithmes terminée.");
    }
}
