package com.algo.service;



import com.algo.base.Algorithm;
import com.algo.entity.AlgorithmEntity;
import com.algo.entity.ExecutionLog;
import com.algo.model.AlgorithmStep;
import com.algo.repository.AlgorithmRepository;
import com.algo.repository.ExecutionLogRepository;
import com.algo.utils.IO;
import jakarta.annotation.PostConstruct;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class AlgorithmService {

    private final ExecutionLogRepository repository;
    private final AlgorithmRepository algorithmRepository;
    private final Map<String, Algorithm> algorithmMap;
    private final SimpMessagingTemplate messagingTemplate;

    public AlgorithmService(ExecutionLogRepository repository, 
                            AlgorithmRepository algorithmRepository,
                            List<Algorithm> algorithms, 
                            SimpMessagingTemplate messagingTemplate) {
        this.repository = repository;
        this.algorithmRepository = algorithmRepository;
        this.messagingTemplate = messagingTemplate;
        this.algorithmMap = new HashMap<>();
        for (var algo : algorithms) {
            this.algorithmMap.put(algo.getId(), algo);
        }
    }

    /// Synchronise les algorithmes en base de données au démarrage.
    @PostConstruct
    public void syncAlgorithms() {
        for (Algorithm algo : algorithmMap.values()) {
            try {
                // Créer un JSON simple manuellement pour éviter les problèmes de dépendance Jackson
                String json = String.format(
                    "{\"id\":\"%s\", \"name\":\"%s\", \"category\":\"%s\"}",
                    algo.getId(), algo.getName(), algo.getCategory()
                );
                
                AlgorithmEntity entity = algorithmRepository.findById(algo.getId())
                    .orElse(new AlgorithmEntity());
                
                entity.setId(algo.getId());
                entity.setName(algo.getName());
                entity.setDescription(algo.getDescription());
                entity.setCategory(algo.getCategory());
                entity.setFullJson(json);
                
                algorithmRepository.save(entity);
            } catch (Exception e) {
                IO.println("Erreur lors de la synchronisation de l'algorithme " + algo.getId() + " : " + e.getMessage());
            }
        }
    }

    /// Récupère un algorithme instancié depuis son JSON en base.
    ///
    /// @param algoId identifiant de l'algorithme.
    /// @return l'algorithme instancié ou null.
    public Algorithm getAlgorithmFromDb(String algoId) {
        return algorithmRepository.findById(algoId)
            .map(entity -> {
                // Pour l'instant on retourne l'instance gérée par Spring
                // mais l'ID vient de la base pour valider l'existence
                return algorithmMap.get(entity.getId());
            })
            .orElse(null);
    }

    /// Exécute un algorithme par son identifiant.
    ///
    /// @param algoId identifiant de l'algorithme.
    /// @param input données d'entrée.
    /// @return liste des logs d'exécution.
    public List<String> execute(String algoId, int[] input) {
        IO.startCapturing();
        
        try {
            var algorithm = getAlgorithmFromDb(algoId);
            if (algorithm != null) {
                var params = new HashMap<String, Object>();
                params.put("input", input.clone());
                // Handle special cases for targets if needed
                if (algoId.contains("search")) {
                    params.put("target", input.length > 0 ? input[0] : 0);
                }
                // Handle specific parameters for complex algorithms
                if (algoId.equals("rat-in-a-maze")) {
                    var maze = new int[][]{
                        {1, 0, 0, 0},
                        {1, 1, 0, 1},
                        {0, 1, 0, 0},
                        {1, 1, 1, 1}
                    };
                    params.put("maze", maze);
                }
                if (algoId.equals("sudoku-solver")) {
                    var sudoku = new int[][]{
                        {3, 0, 6, 5, 0, 8, 4, 0, 0},
                        {5, 2, 0, 0, 0, 0, 0, 0, 0},
                        {0, 8, 7, 0, 0, 0, 0, 3, 1},
                        {0, 0, 3, 0, 1, 0, 0, 8, 0},
                        {9, 0, 0, 8, 6, 3, 0, 0, 5},
                        {0, 5, 0, 0, 9, 0, 6, 0, 0},
                        {1, 3, 0, 0, 0, 0, 2, 5, 0},
                        {0, 0, 0, 0, 0, 0, 0, 7, 4},
                        {0, 0, 5, 2, 0, 6, 3, 0, 0}
                    };
                    params.put("sudoku", sudoku);
                }
                if (algoId.equals("graph-coloring")) {
                    var matrix = new int[][]{
                        {0, 1, 1, 1},
                        {1, 0, 1, 0},
                        {1, 1, 0, 1},
                        {1, 0, 1, 0}
                    };
                    params.put("matrix", matrix);
                    params.put("m", input.length > 0 ? input[0] : 3);
                }
                if (algoId.equals("knights-tour")) {
                    params.put("n", input.length > 0 ? input[0] : 5);
                }
                if (algoId.equals("n-queens")) {
                    params.put("n", input.length > 0 ? input[0] : 8);
                }
                
                algorithm.execute(params, step -> {
                    messagingTemplate.convertAndSend("/topic/steps", step);
                    // Optionnel : ajouter un petit délai pour la visualisation en temps réel
                    try { Thread.sleep(500); } catch (InterruptedException ignored) {}
                });
            } else {
                // No more fallback needed as all algorithms are refactored
                IO.println("Algorithme non supporté : " + algoId);
            }
        } catch (Exception e) {
            IO.println("Erreur lors de l'exécution : " + e.getMessage());
            e.printStackTrace();
        }

        var logs = IO.stopCapturing();
        
        // Save to DB
        try {
            var log = new ExecutionLog();
            log.setAlgorithmId(algoId);
            var algorithm = algorithmMap.get(algoId);
            log.setAlgorithmName(algorithm != null ? algorithm.getName() : algoId);
            log.setInputData(Arrays.toString(input));
            log.setOutputLogs(logs.stream().collect(Collectors.joining("\n")));
            repository.save(log);
        } catch (Exception e) {
            IO.println("Erreur lors de la sauvegarde du log : " + e.getMessage());
        }

        return logs;
    }
}
